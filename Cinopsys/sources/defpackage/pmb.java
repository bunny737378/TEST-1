package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class pmb {
    public static final pmb q;
    public static final pmb t;
    public static final pmb u;
    public static final /* synthetic */ pmb[] v;

    static {
        pmb pmbVar = new pmb("Unknown", 0);
        q = pmbVar;
        pmb pmbVar2 = new pmb("Dispatching", 1);
        t = pmbVar2;
        pmb pmbVar3 = new pmb("NotDispatching", 2);
        u = pmbVar3;
        v = new pmb[]{pmbVar, pmbVar2, pmbVar3};
    }

    public static pmb valueOf(String str) {
        return (pmb) Enum.valueOf(pmb.class, str);
    }

    public static pmb[] values() {
        return (pmb[]) v.clone();
    }
}
