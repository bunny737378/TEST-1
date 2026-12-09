package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class acb {
    public static final acb q;
    public static final acb t;
    public static final acb u;
    public static final /* synthetic */ acb[] v;

    static {
        acb acbVar = new acb("ALL_TIME", 0);
        q = acbVar;
        acb acbVar2 = new acb("MONTH", 1);
        t = acbVar2;
        acb acbVar3 = new acb("YEAR", 2);
        u = acbVar3;
        v = new acb[]{acbVar, acbVar2, acbVar3};
    }

    public static acb valueOf(String str) {
        return (acb) Enum.valueOf(acb.class, str);
    }

    public static acb[] values() {
        return (acb[]) v.clone();
    }
}
