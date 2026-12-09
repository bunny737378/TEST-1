package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ukb {
    public static final /* synthetic */ ukb[] A;
    public static final ukb q;
    public static final ukb t;
    public static final ukb u;
    public static final ukb v;
    public static final ukb w;
    public static final ukb x;
    public static final ukb y;
    public static final ukb z;

    static {
        ukb ukbVar = new ukb("UNKNOWN", 0);
        q = ukbVar;
        ukb ukbVar2 = new ukb("SMALL", 1);
        t = ukbVar2;
        ukb ukbVar3 = new ukb("MEDIUM", 2);
        u = ukbVar3;
        ukb ukbVar4 = new ukb("LARGE", 3);
        v = ukbVar4;
        ukb ukbVar5 = new ukb("HD720", 4);
        w = ukbVar5;
        ukb ukbVar6 = new ukb("HD1080", 5);
        x = ukbVar6;
        ukb ukbVar7 = new ukb("HIGH_RES", 6);
        y = ukbVar7;
        ukb ukbVar8 = new ukb("DEFAULT", 7);
        z = ukbVar8;
        A = new ukb[]{ukbVar, ukbVar2, ukbVar3, ukbVar4, ukbVar5, ukbVar6, ukbVar7, ukbVar8};
    }

    public static ukb valueOf(String str) {
        return (ukb) Enum.valueOf(ukb.class, str);
    }

    public static ukb[] values() {
        return (ukb[]) A.clone();
    }
}
