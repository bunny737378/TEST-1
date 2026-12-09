package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class i0g {
    public static final h0g Companion;
    public static final zj7 q;
    public static final i0g t;
    public static final i0g u;
    public static final i0g v;
    public static final /* synthetic */ i0g[] w;
    public static final /* synthetic */ ws4 x;

    static {
        i0g i0gVar = new i0g("FOLLOWERS", 0);
        t = i0gVar;
        i0g i0gVar2 = new i0g("FOLLOWING", 1);
        u = i0gVar2;
        i0g i0gVar3 = new i0g("FRIENDS", 2);
        v = i0gVar3;
        i0g[] i0gVarArr = {i0gVar, i0gVar2, i0gVar3};
        w = i0gVarArr;
        x = new ws4(i0gVarArr);
        Companion = new h0g();
        q = e77.H(ip7.t, new anf((byte) 11));
    }

    public static i0g valueOf(String str) {
        return (i0g) Enum.valueOf(i0g.class, str);
    }

    public static i0g[] values() {
        return (i0g[]) w.clone();
    }
}
