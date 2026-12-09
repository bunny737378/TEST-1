package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class qbk {
    public static final qbk A;
    public static final /* synthetic */ qbk[] B;
    public static final qbk q;
    public static final qbk t;
    public static final qbk u;
    public static final qbk v;
    public static final qbk w;
    public static final qbk x;
    public static final qbk y;
    public static final qbk z;

    static {
        qbk qbkVar = new qbk("INT", 0);
        q = qbkVar;
        qbk qbkVar2 = new qbk("LONG", 1);
        t = qbkVar2;
        qbk qbkVar3 = new qbk("FLOAT", 2);
        u = qbkVar3;
        qbk qbkVar4 = new qbk("DOUBLE", 3);
        v = qbkVar4;
        qbk qbkVar5 = new qbk("BOOLEAN", 4);
        w = qbkVar5;
        qbk qbkVar6 = new qbk("STRING", 5);
        x = qbkVar6;
        vt1 vt1Var = st1.t;
        qbk qbkVar7 = new qbk("BYTE_STRING", 6);
        y = qbkVar7;
        qbk qbkVar8 = new qbk("ENUM", 7);
        z = qbkVar8;
        qbk qbkVar9 = new qbk("MESSAGE", 8);
        A = qbkVar9;
        B = new qbk[]{qbkVar, qbkVar2, qbkVar3, qbkVar4, qbkVar5, qbkVar6, qbkVar7, qbkVar8, qbkVar9};
    }

    public static qbk valueOf(String str) {
        return (qbk) Enum.valueOf(qbk.class, str);
    }

    public static qbk[] values() {
        return (qbk[]) B.clone();
    }
}
