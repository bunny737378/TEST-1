package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class elb {
    public static final elb q;
    public static final elb t;
    public static final /* synthetic */ elb[] u;

    static {
        elb elbVar = new elb("MOVIE", 0);
        q = elbVar;
        elb elbVar2 = new elb("SERIES", 1);
        t = elbVar2;
        u = new elb[]{elbVar, elbVar2};
    }

    public static elb valueOf(String str) {
        return (elb) Enum.valueOf(elb.class, str);
    }

    public static elb[] values() {
        return (elb[]) u.clone();
    }
}
