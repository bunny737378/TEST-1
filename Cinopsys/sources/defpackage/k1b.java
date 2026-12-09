package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class k1b {
    public static final k1b q;
    public static final k1b t;
    public static final k1b u;
    public static final /* synthetic */ k1b[] v;

    static {
        k1b k1bVar = new k1b("NONE", 0);
        q = k1bVar;
        k1b k1bVar2 = new k1b("ZERO", 1);
        t = k1bVar2;
        k1b k1bVar3 = new k1b("SPACE", 2);
        u = k1bVar3;
        v = new k1b[]{k1bVar, k1bVar2, k1bVar3};
    }

    public static k1b valueOf(String str) {
        return (k1b) Enum.valueOf(k1b.class, str);
    }

    public static k1b[] values() {
        return (k1b[]) v.clone();
    }
}
