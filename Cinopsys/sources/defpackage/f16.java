package defpackage;

import android.content.res.Configuration;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f16 extends fu5 implements gt5 {
    public static final f16 z = new f16(1, d26.class, "readPlatformGlassSystemAppearance", "readPlatformGlassSystemAppearance(Ldev/chrisbanes/haze/HazeEffectLifecycleScope;)Ldev/chrisbanes/haze/glass/GlassSystemAppearance;", 1);

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        w86 w86Var = (w86) obj;
        w86Var.getClass();
        return (((Configuration) w86Var.a(st.a)).uiMode & 48) == 32 ? c26.t : c26.q;
    }
}
