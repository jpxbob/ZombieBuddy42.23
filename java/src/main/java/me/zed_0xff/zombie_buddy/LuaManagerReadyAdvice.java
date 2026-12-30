package me.zed_0xff.zombie_buddy;

import net.bytebuddy.asm.Advice;

public class LuaManagerReadyAdvice {
    @Advice.OnMethodExit
    public static void afterLuaManagerClinit() {
        Exposer.exposeClass("zombie.Lua.LuaManager");
    }
}