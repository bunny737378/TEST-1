package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class kcc {
    public static final kcc q;
    public static final kcc t;
    public static final kcc u;
    public static final /* synthetic */ kcc[] v;

    static {
        kcc kccVar = new kcc("MOVIES", 0);
        q = kccVar;
        kcc kccVar2 = new kcc("SHOWS", 1);
        t = kccVar2;
        kcc kccVar3 = new kcc("ANIME", 2);
        u = kccVar3;
        v = new kcc[]{kccVar, kccVar2, kccVar3};
    }

    public static kcc valueOf(String str) {
        return (kcc) Enum.valueOf(kcc.class, str);
    }

    public static kcc[] values() {
        return (kcc[]) v.clone();
    }
}
