package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class ypk {
    public static final ypk u;
    public static final ypk v;
    public static final ypk w;
    public static final /* synthetic */ ypk[] x;
    public final zpk q;
    public final byte t;

    /* JADX INFO: Fake field, exist only in values array */
    ypk EF1;

    /* JADX INFO: Fake field, exist only in values array */
    ypk EF2;

    /* JADX INFO: Fake field, exist only in values array */
    ypk EF0;

    static {
        ypk ypkVar = new ypk("DOUBLE", 0, zpk.v, 1);
        ypk ypkVar2 = new ypk("FLOAT", 1, zpk.u, 5);
        zpk zpkVar = zpk.t;
        ypk ypkVar3 = new ypk("INT64", 2, zpkVar, 0);
        ypk ypkVar4 = new ypk("UINT64", 3, zpkVar, 0);
        zpk zpkVar2 = zpk.q;
        ypk ypkVar5 = new ypk("INT32", 4, zpkVar2, 0);
        ypk ypkVar6 = new ypk("FIXED64", 5, zpkVar, 1);
        ypk ypkVar7 = new ypk("FIXED32", 6, zpkVar2, 5);
        ypk ypkVar8 = new ypk("BOOL", 7, zpk.w, 0);
        ypk ypkVar9 = new ypk("STRING", 8, zpk.x, 2);
        u = ypkVar9;
        zpk zpkVar3 = zpk.A;
        ypk ypkVar10 = new ypk("GROUP", 9, zpkVar3, 3);
        v = ypkVar10;
        ypk ypkVar11 = new ypk("MESSAGE", 10, zpkVar3, 2);
        w = ypkVar11;
        x = new ypk[]{ypkVar, ypkVar2, ypkVar3, ypkVar4, ypkVar5, ypkVar6, ypkVar7, ypkVar8, ypkVar9, ypkVar10, ypkVar11, new ypk("BYTES", 11, zpk.y, 2), new ypk("UINT32", 12, zpkVar2, 0), new ypk("ENUM", 13, zpk.z, 0), new ypk("SFIXED32", 14, zpkVar2, 5), new ypk("SFIXED64", 15, zpkVar, 1), new ypk("SINT32", 16, zpkVar2, 0), new ypk("SINT64", 17, zpkVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ypk(String str, int i, zpk zpkVar, int i2) {
        super(str, i);
        this.q = zpkVar;
        this.t = i2;
    }

    public static ypk[] values() {
        return (ypk[]) x.clone();
    }

    public final zpk a() {
        return this.q;
    }

    public final int b() {
        return this.t;
    }
}
