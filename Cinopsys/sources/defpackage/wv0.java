package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class wv0 {
    public static final ov0 Companion;
    public static final wv0 q;
    public static final zj7 t;
    public static final wv0 u;
    public static final wv0 v;
    public static final wv0 w;
    public static final wv0 x;
    public static final /* synthetic */ wv0[] y;
    public static final /* synthetic */ ws4 z;

    static {
        wv0 wv0Var = new wv0("TRAKT", 0);
        u = wv0Var;
        wv0 wv0Var2 = new wv0("SIMKL", 1);
        v = wv0Var2;
        wv0 wv0Var3 = new wv0("MDBLIST", 2);
        w = wv0Var3;
        wv0 wv0Var4 = new wv0("WETRAKR", 3);
        x = wv0Var4;
        wv0[] wv0VarArr = {wv0Var, wv0Var2, wv0Var3, wv0Var4};
        y = wv0VarArr;
        z = new ws4(wv0VarArr);
        Companion = new ov0();
        q = wv0Var;
        t = e77.H(ip7.t, new wg((byte) 4));
    }

    public static wv0 valueOf(String str) {
        return (wv0) Enum.valueOf(wv0.class, str);
    }

    public static wv0[] values() {
        return (wv0[]) y.clone();
    }
}
