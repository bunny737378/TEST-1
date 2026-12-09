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
public final class q5l {
    public static final q5l u;
    public static final q5l v;
    public static final q5l w;
    public static final /* synthetic */ q5l[] x;
    public final s5l q;
    public final byte t;

    /* JADX INFO: Fake field, exist only in values array */
    q5l EF1;

    /* JADX INFO: Fake field, exist only in values array */
    q5l EF2;

    /* JADX INFO: Fake field, exist only in values array */
    q5l EF0;

    static {
        q5l q5lVar = new q5l("DOUBLE", 0, s5l.v, 1);
        q5l q5lVar2 = new q5l("FLOAT", 1, s5l.u, 5);
        s5l s5lVar = s5l.t;
        q5l q5lVar3 = new q5l("INT64", 2, s5lVar, 0);
        q5l q5lVar4 = new q5l("UINT64", 3, s5lVar, 0);
        s5l s5lVar2 = s5l.q;
        q5l q5lVar5 = new q5l("INT32", 4, s5lVar2, 0);
        q5l q5lVar6 = new q5l("FIXED64", 5, s5lVar, 1);
        q5l q5lVar7 = new q5l("FIXED32", 6, s5lVar2, 5);
        q5l q5lVar8 = new q5l("BOOL", 7, s5l.w, 0);
        q5l q5lVar9 = new q5l("STRING", 8, s5l.x, 2);
        u = q5lVar9;
        s5l s5lVar3 = s5l.A;
        q5l q5lVar10 = new q5l("GROUP", 9, s5lVar3, 3);
        v = q5lVar10;
        q5l q5lVar11 = new q5l("MESSAGE", 10, s5lVar3, 2);
        w = q5lVar11;
        x = new q5l[]{q5lVar, q5lVar2, q5lVar3, q5lVar4, q5lVar5, q5lVar6, q5lVar7, q5lVar8, q5lVar9, q5lVar10, q5lVar11, new q5l("BYTES", 11, s5l.y, 2), new q5l("UINT32", 12, s5lVar2, 0), new q5l("ENUM", 13, s5l.z, 0), new q5l("SFIXED32", 14, s5lVar2, 5), new q5l("SFIXED64", 15, s5lVar, 1), new q5l("SINT32", 16, s5lVar2, 0), new q5l("SINT64", 17, s5lVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q5l(String str, int i, s5l s5lVar, int i2) {
        super(str, i);
        this.q = s5lVar;
        this.t = i2;
    }

    public static q5l[] values() {
        return (q5l[]) x.clone();
    }

    public final int a() {
        return this.t;
    }

    public final s5l b() {
        return this.q;
    }
}
