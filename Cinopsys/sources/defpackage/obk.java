package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public class obk {
    public static final gbk u;
    public static final ibk v;
    public static final kbk w;
    public static final /* synthetic */ obk[] x;
    public final qbk q;
    public final byte t;

    /* JADX INFO: Fake field, exist only in values array */
    obk EF0;

    /* JADX INFO: Fake field, exist only in values array */
    obk EF1;

    /* JADX INFO: Fake field, exist only in values array */
    obk EF2;

    static {
        obk obkVar = new obk("DOUBLE", 0, qbk.v, 1);
        obk obkVar2 = new obk("FLOAT", 1, qbk.u, 5);
        qbk qbkVar = qbk.t;
        obk obkVar3 = new obk("INT64", 2, qbkVar, 0);
        obk obkVar4 = new obk("UINT64", 3, qbkVar, 0);
        qbk qbkVar2 = qbk.q;
        obk obkVar5 = new obk("INT32", 4, qbkVar2, 0);
        obk obkVar6 = new obk("FIXED64", 5, qbkVar, 1);
        obk obkVar7 = new obk("FIXED32", 6, qbkVar2, 5);
        obk obkVar8 = new obk("BOOL", 7, qbk.w, 0);
        gbk gbkVar = new gbk("STRING", 8, qbk.x, 2);
        u = gbkVar;
        qbk qbkVar3 = qbk.A;
        ibk ibkVar = new ibk("GROUP", 9, qbkVar3, 3);
        v = ibkVar;
        kbk kbkVar = new kbk("MESSAGE", 10, qbkVar3, 2);
        w = kbkVar;
        x = new obk[]{obkVar, obkVar2, obkVar3, obkVar4, obkVar5, obkVar6, obkVar7, obkVar8, gbkVar, ibkVar, kbkVar, new mbk("BYTES", 11, qbk.y, 2), new obk("UINT32", 12, qbkVar2, 0), new obk("ENUM", 13, qbk.z, 0), new obk("SFIXED32", 14, qbkVar2, 5), new obk("SFIXED64", 15, qbkVar, 1), new obk("SINT32", 16, qbkVar2, 0), new obk("SINT64", 17, qbkVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public obk(String str, int i, qbk qbkVar, int i2) {
        super(str, i);
        this.q = qbkVar;
        this.t = i2;
    }

    public static obk valueOf(String str) {
        return (obk) Enum.valueOf(obk.class, str);
    }

    public static obk[] values() {
        return (obk[]) x.clone();
    }
}
