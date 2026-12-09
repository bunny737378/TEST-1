package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class q3j {
    public static final p3j Companion;
    public static final zj7 q;
    public static final q3j t;
    public static final q3j u;
    public static final q3j v;
    public static final /* synthetic */ q3j[] w;

    static {
        q3j q3jVar = new q3j("WATCHED", 0);
        t = q3jVar;
        q3j q3jVar2 = new q3j("FINISHED", 1);
        u = q3jVar2;
        q3j q3jVar3 = new q3j("CAUGHT_UP", 2);
        v = q3jVar3;
        w = new q3j[]{q3jVar, q3jVar2, q3jVar3};
        Companion = new p3j();
        q = e77.H(ip7.t, new avi((byte) 7));
    }

    public static q3j valueOf(String str) {
        return (q3j) Enum.valueOf(q3j.class, str);
    }

    public static q3j[] values() {
        return (q3j[]) w.clone();
    }
}
