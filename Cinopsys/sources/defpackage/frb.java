package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class frb {
    public static final frb q;
    public static final frb t;
    public static final frb u;
    public static final /* synthetic */ frb[] v;

    static {
        frb frbVar = new frb("DEFAULT", 0);
        q = frbVar;
        frb frbVar2 = new frb("VERY_LOW", 1);
        t = frbVar2;
        frb frbVar3 = new frb("HIGHEST", 2);
        u = frbVar3;
        v = new frb[]{frbVar, frbVar2, frbVar3};
    }

    public static frb valueOf(String str) {
        return (frb) Enum.valueOf(frb.class, str);
    }

    public static frb[] values() {
        return (frb[]) v.clone();
    }
}
