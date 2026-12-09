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
/* JADX INFO: loaded from: classes.dex */
public final class q0l {
    public static final q0l t;
    public static final q0l u;
    public static final q0l[] v;
    public static final /* synthetic */ q0l[] w;
    public final byte q;

    /* JADX INFO: Fake field, exist only in values array */
    q0l EF0;

    static {
        e2l e2lVar = e2l.DOUBLE;
        q0l q0lVar = new q0l("DOUBLE", 0, 0, 1, e2lVar);
        e2l e2lVar2 = e2l.FLOAT;
        q0l q0lVar2 = new q0l("FLOAT", 1, 1, 1, e2lVar2);
        e2l e2lVar3 = e2l.LONG;
        q0l q0lVar3 = new q0l("INT64", 2, 2, 1, e2lVar3);
        q0l q0lVar4 = new q0l("UINT64", 3, 3, 1, e2lVar3);
        e2l e2lVar4 = e2l.INT;
        q0l q0lVar5 = new q0l("INT32", 4, 4, 1, e2lVar4);
        q0l q0lVar6 = new q0l("FIXED64", 5, 5, 1, e2lVar3);
        q0l q0lVar7 = new q0l("FIXED32", 6, 6, 1, e2lVar4);
        e2l e2lVar5 = e2l.BOOLEAN;
        q0l q0lVar8 = new q0l("BOOL", 7, 7, 1, e2lVar5);
        e2l e2lVar6 = e2l.STRING;
        q0l q0lVar9 = new q0l("STRING", 8, 8, 1, e2lVar6);
        e2l e2lVar7 = e2l.MESSAGE;
        q0l q0lVar10 = new q0l("MESSAGE", 9, 9, 1, e2lVar7);
        e2l e2lVar8 = e2l.BYTE_STRING;
        q0l q0lVar11 = new q0l("BYTES", 10, 10, 1, e2lVar8);
        q0l q0lVar12 = new q0l("UINT32", 11, 11, 1, e2lVar4);
        e2l e2lVar9 = e2l.ENUM;
        q0l q0lVar13 = new q0l("ENUM", 12, 12, 1, e2lVar9);
        q0l q0lVar14 = new q0l("SFIXED32", 13, 13, 1, e2lVar4);
        q0l q0lVar15 = new q0l("SFIXED64", 14, 14, 1, e2lVar3);
        q0l q0lVar16 = new q0l("SINT32", 15, 15, 1, e2lVar4);
        q0l q0lVar17 = new q0l("SINT64", 16, 16, 1, e2lVar3);
        q0l q0lVar18 = new q0l("GROUP", 17, 17, 1, e2lVar7);
        q0l q0lVar19 = new q0l("DOUBLE_LIST", 18, 18, 2, e2lVar);
        q0l q0lVar20 = new q0l("FLOAT_LIST", 19, 19, 2, e2lVar2);
        q0l q0lVar21 = new q0l("INT64_LIST", 20, 20, 2, e2lVar3);
        q0l q0lVar22 = new q0l("UINT64_LIST", 21, 21, 2, e2lVar3);
        q0l q0lVar23 = new q0l("INT32_LIST", 22, 22, 2, e2lVar4);
        q0l q0lVar24 = new q0l("FIXED64_LIST", 23, 23, 2, e2lVar3);
        q0l q0lVar25 = new q0l("FIXED32_LIST", 24, 24, 2, e2lVar4);
        q0l q0lVar26 = new q0l("BOOL_LIST", 25, 25, 2, e2lVar5);
        q0l q0lVar27 = new q0l("STRING_LIST", 26, 26, 2, e2lVar6);
        q0l q0lVar28 = new q0l("MESSAGE_LIST", 27, 27, 2, e2lVar7);
        q0l q0lVar29 = new q0l("BYTES_LIST", 28, 28, 2, e2lVar8);
        q0l q0lVar30 = new q0l("UINT32_LIST", 29, 29, 2, e2lVar4);
        q0l q0lVar31 = new q0l("ENUM_LIST", 30, 30, 2, e2lVar9);
        q0l q0lVar32 = new q0l("SFIXED32_LIST", 31, 31, 2, e2lVar4);
        q0l q0lVar33 = new q0l("SFIXED64_LIST", 32, 32, 2, e2lVar3);
        q0l q0lVar34 = new q0l("SINT32_LIST", 33, 33, 2, e2lVar4);
        q0l q0lVar35 = new q0l("SINT64_LIST", 34, 34, 2, e2lVar3);
        q0l q0lVar36 = new q0l("DOUBLE_LIST_PACKED", 35, 35, 3, e2lVar);
        t = q0lVar36;
        q0l q0lVar37 = new q0l("FLOAT_LIST_PACKED", 36, 36, 3, e2lVar2);
        q0l q0lVar38 = new q0l("INT64_LIST_PACKED", 37, 37, 3, e2lVar3);
        q0l q0lVar39 = new q0l("UINT64_LIST_PACKED", 38, 38, 3, e2lVar3);
        q0l q0lVar40 = new q0l("INT32_LIST_PACKED", 39, 39, 3, e2lVar4);
        q0l q0lVar41 = new q0l("FIXED64_LIST_PACKED", 40, 40, 3, e2lVar3);
        q0l q0lVar42 = new q0l("FIXED32_LIST_PACKED", 41, 41, 3, e2lVar4);
        q0l q0lVar43 = new q0l("BOOL_LIST_PACKED", 42, 42, 3, e2lVar5);
        q0l q0lVar44 = new q0l("UINT32_LIST_PACKED", 43, 43, 3, e2lVar4);
        q0l q0lVar45 = new q0l("ENUM_LIST_PACKED", 44, 44, 3, e2lVar9);
        q0l q0lVar46 = new q0l("SFIXED32_LIST_PACKED", 45, 45, 3, e2lVar4);
        q0l q0lVar47 = new q0l("SFIXED64_LIST_PACKED", 46, 46, 3, e2lVar3);
        q0l q0lVar48 = new q0l("SINT32_LIST_PACKED", 47, 47, 3, e2lVar4);
        q0l q0lVar49 = new q0l("SINT64_LIST_PACKED", 48, 48, 3, e2lVar3);
        u = q0lVar49;
        w = new q0l[]{q0lVar, q0lVar2, q0lVar3, q0lVar4, q0lVar5, q0lVar6, q0lVar7, q0lVar8, q0lVar9, q0lVar10, q0lVar11, q0lVar12, q0lVar13, q0lVar14, q0lVar15, q0lVar16, q0lVar17, q0lVar18, q0lVar19, q0lVar20, q0lVar21, q0lVar22, q0lVar23, q0lVar24, q0lVar25, q0lVar26, q0lVar27, q0lVar28, q0lVar29, q0lVar30, q0lVar31, q0lVar32, q0lVar33, q0lVar34, q0lVar35, q0lVar36, q0lVar37, q0lVar38, q0lVar39, q0lVar40, q0lVar41, q0lVar42, q0lVar43, q0lVar44, q0lVar45, q0lVar46, q0lVar47, q0lVar48, q0lVar49, new q0l("GROUP_LIST", 49, 49, 2, e2lVar7), new q0l("MAP", 50, 50, 4, e2l.VOID)};
        q0l[] q0lVarArrValues = values();
        v = new q0l[q0lVarArrValues.length];
        for (q0l q0lVar50 : q0lVarArrValues) {
            v[q0lVar50.q] = q0lVar50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q0l(String str, int i, int i2, int i3, e2l e2lVar) {
        super(str, i);
        this.q = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            Class cls = e2lVar.q;
        }
        if (i3 == 1) {
            e2l e2lVar2 = e2l.VOID;
            e2lVar.ordinal();
        }
    }

    public static q0l[] values() {
        return (q0l[]) w.clone();
    }
}
