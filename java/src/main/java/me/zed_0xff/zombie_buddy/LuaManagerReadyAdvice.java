package me.zed_0xff.zombie_buddy;

import me.zed_0xff.zombie_buddy.annotations.Patch;
import net.bytebuddy.asm.Advice;

@Patch(className = "zombie.Lua.LuaManager")
public class LuaManagerReadyAdvice {
    @Advice.OnMethodExit
    public static void afterLuaManagerClinit() {
        Exposer.exposeClass("zombie.Lua.LuaManager");
    }
}