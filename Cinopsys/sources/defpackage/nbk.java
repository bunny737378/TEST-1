package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'u' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public class nbk {
    public static final nbk u;
    public static final fbk v;
    public static final hbk w;
    public static final /* synthetic */ nbk[] x;
    public final pbk q;
    public final byte t;

    /* JADX INFO: Fake field, exist only in values array */
    nbk EF0;

    /* JADX INFO: Fake field, exist only in values array */
    nbk EF1;

    static {
        nbk nbkVar = new nbk("DOUBLE", 0, pbk.v, 1);
        nbk nbkVar2 = new nbk("FLOAT", 1, pbk.u, 5);
        pbk pbkVar = pbk.t;
        nbk nbkVar3 = new nbk("INT64", 2, pbkVar, 0);
        u = nbkVar3;
        nbk nbkVar4 = new nbk("UINT64", 3, pbkVar, 0);
        pbk pbkVar2 = pbk.q;
        nbk nbkVar5 = new nbk("INT32", 4, pbkVar2, 0);
        nbk nbkVar6 = new nbk("FIXED64", 5, pbkVar, 1);
        nbk nbkVar7 = new nbk("FIXED32", 6, pbkVar2, 5);
        nbk nbkVar8 = new nbk("BOOL", 7, pbk.w, 0);
        fbk fbkVar = new fbk("STRING", 8, pbk.x, 2);
        v = fbkVar;
        pbk pbkVar3 = pbk.A;
        hbk hbkVar = new hbk("GROUP", 9, pbkVar3, 3);
        w = hbkVar;
        x = new nbk[]{nbkVar, nbkVar2, nbkVar3, nbkVar4, nbkVar5, nbkVar6, nbkVar7, nbkVar8, fbkVar, hbkVar, new jbk("MESSAGE", 10, pbkVar3, 2), new lbk("BYTES", 11, pbk.y, 2), new nbk("UINT32", 12, pbkVar2, 0), new nbk("ENUM", 13, pbk.z, 0), new nbk("SFIXED32", 14, pbkVar2, 5), new nbk("SFIXED64", 15, pbkVar, 1), new nbk("SINT32", 16, pbkVar2, 0), new nbk("SINT64", 17, pbkVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public nbk(String str, int i, pbk pbkVar, int i2) {
        super(str, i);
        this.q = pbkVar;
        this.t = i2;
    }

    public static nbk valueOf(String str) {
        return (nbk) Enum.valueOf(nbk.class, str);
    }

    public static nbk[] values() {
        return (nbk[]) x.clone();
    }
}
