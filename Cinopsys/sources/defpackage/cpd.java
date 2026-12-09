package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class cpd {
    public static final cpd q;
    public static final cpd t;
    public static final cpd u;
    public static final /* synthetic */ cpd[] v;

    static {
        cpd cpdVar = new cpd("OnlyThis", 0);
        q = cpdVar;
        cpd cpdVar2 = new cpd("ThisSeason", 1);
        t = cpdVar2;
        cpd cpdVar3 = new cpd("AllPrevious", 2);
        u = cpdVar3;
        v = new cpd[]{cpdVar, cpdVar2, cpdVar3};
    }

    public static cpd valueOf(String str) {
        return (cpd) Enum.valueOf(cpd.class, str);
    }

    public static cpd[] values() {
        return (cpd[]) v.clone();
    }
}
