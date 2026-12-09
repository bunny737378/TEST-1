package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class epi {
    public static final epi q;
    public static final epi t;
    public static final epi u;
    public static final epi v;
    public static final /* synthetic */ epi[] w;

    static {
        epi epiVar = new epi("EARNED", 0);
        q = epiVar;
        epi epiVar2 = new epi("NEW_LEVEL", 1);
        t = epiVar2;
        epi epiVar3 = new epi("TOP", 2);
        u = epiVar3;
        epi epiVar4 = new epi("SECRET", 3);
        v = epiVar4;
        w = new epi[]{epiVar, epiVar2, epiVar3, epiVar4};
    }

    public static epi valueOf(String str) {
        return (epi) Enum.valueOf(epi.class, str);
    }

    public static epi[] values() {
        return (epi[]) w.clone();
    }
}
