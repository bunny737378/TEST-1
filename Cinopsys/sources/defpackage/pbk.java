package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class pbk {
    public static final pbk A;
    public static final /* synthetic */ pbk[] B;
    public static final pbk q;
    public static final pbk t;
    public static final pbk u;
    public static final pbk v;
    public static final pbk w;
    public static final pbk x;
    public static final pbk y;
    public static final pbk z;

    static {
        pbk pbkVar = new pbk("INT", 0);
        q = pbkVar;
        pbk pbkVar2 = new pbk("LONG", 1);
        t = pbkVar2;
        pbk pbkVar3 = new pbk("FLOAT", 2);
        u = pbkVar3;
        pbk pbkVar4 = new pbk("DOUBLE", 3);
        v = pbkVar4;
        pbk pbkVar5 = new pbk("BOOLEAN", 4);
        w = pbkVar5;
        pbk pbkVar6 = new pbk("STRING", 5);
        x = pbkVar6;
        ut1 ut1Var = rt1.t;
        pbk pbkVar7 = new pbk("BYTE_STRING", 6);
        y = pbkVar7;
        pbk pbkVar8 = new pbk("ENUM", 7);
        z = pbkVar8;
        pbk pbkVar9 = new pbk("MESSAGE", 8);
        A = pbkVar9;
        B = new pbk[]{pbkVar, pbkVar2, pbkVar3, pbkVar4, pbkVar5, pbkVar6, pbkVar7, pbkVar8, pbkVar9};
    }

    public static pbk valueOf(String str) {
        return (pbk) Enum.valueOf(pbk.class, str);
    }

    public static pbk[] values() {
        return (pbk[]) B.clone();
    }
}
