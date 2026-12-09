package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class vkb {
    public static final vkb A;
    public static final /* synthetic */ vkb[] B;
    public static final vkb q;
    public static final vkb t;
    public static final vkb u;
    public static final vkb v;
    public static final vkb w;
    public static final vkb x;
    public static final vkb y;
    public static final vkb z;

    static {
        vkb vkbVar = new vkb("UNKNOWN", 0);
        q = vkbVar;
        vkb vkbVar2 = new vkb("RATE_0_25", 1);
        t = vkbVar2;
        vkb vkbVar3 = new vkb("RATE_0_5", 2);
        u = vkbVar3;
        vkb vkbVar4 = new vkb("RATE_0_75", 3);
        v = vkbVar4;
        vkb vkbVar5 = new vkb("RATE_1", 4);
        w = vkbVar5;
        vkb vkbVar6 = new vkb("RATE_1_25", 5);
        x = vkbVar6;
        vkb vkbVar7 = new vkb("RATE_1_5", 6);
        y = vkbVar7;
        vkb vkbVar8 = new vkb("RATE_1_75", 7);
        z = vkbVar8;
        vkb vkbVar9 = new vkb("RATE_2", 8);
        A = vkbVar9;
        B = new vkb[]{vkbVar, vkbVar2, vkbVar3, vkbVar4, vkbVar5, vkbVar6, vkbVar7, vkbVar8, vkbVar9};
    }

    public static vkb valueOf(String str) {
        return (vkb) Enum.valueOf(vkb.class, str);
    }

    public static vkb[] values() {
        return (vkb[]) B.clone();
    }
}
