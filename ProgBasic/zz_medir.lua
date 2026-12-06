local A = luatexbase.new_attribute("zzparstart")
local HL = node.id("hlist"); local GL = node.id("glyph")
luatexbase.add_to_callback("post_linebreak_filter", function(head)
  for n in node.traverse_id(HL, head) do
    if n.subtype == 1 then node.set_attribute(n, A, 1); break end
  end
  return head
end, "zzmark")
local function isheading(n)
  for g in node.traverse_id(GL, n.list) do
    if g.char >= 65 then
    local f = font.getfont(g.font)
    local nm = f and (f.name or f.fullname or "") or ""
    return nm:lower():find("sans") ~= nil and nm:lower():find("mono") == nil
    end
  end
  return true
end
function zzcount()
  local b = tex.box[255]; local starts, cont, first = 0, 0, true
  if b then
    for n in node.traverse_id(HL, b.list) do
      if n.subtype == 1 and not isheading(n) then
        if node.has_attribute(n, A) then starts = starts + 1
        elseif first then cont = 1 end
        first = false
      end
    end
  end
  tex.sprint(tostring(starts + cont))
end
local function fname(n)
  for g in node.traverse_id(GL, n.list) do
    if g.char >= 65 then local f=font.getfont(g.font); return (f and (f.name or f.fullname) or "?"):gsub("%s","_") end
  end
  return "none"
end
function zzwo()
  local b = tex.box[255]; local top, topdone, started = 0, false, false
  local lastlines, lastkind, lastfont = 0, "x", "none"
  if b then
    for n in node.traverse(b.list) do
      if n.id == HL and n.subtype == 1 then
        local h = isheading(n)
        local s = node.has_attribute(n, A)
        if not topdone then
          if not s and not h then top = top + 1
          else topdone = true end
        end
        if top > 0 and s then topdone = true end
        started = true
        if h then lastkind = "H"; lastlines = 1
        elseif s then lastkind = "S"; lastlines = 1
        else lastlines = lastlines + 1 end
        lastfont = fname(n)
      elseif n.id == HL or n.id == node.id("vlist") or n.id == node.id("rule") then
        if n.id ~= HL or n.subtype ~= 1 then
          if started then lastkind = "B"; lastlines = 0 end
          started = true
          if not topdone then topdone = true end
        end
      end
    end
  end
  tex.sprint("W " .. top .. " " .. lastkind .. " " .. lastlines .. " " .. lastfont)
end
