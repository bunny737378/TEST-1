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
public final class cok {
    public static final cok t;
    public static final cok u;
    public static final cok[] v;
    public static final /* synthetic */ cok[] w;
    public final byte q;

    /* JADX INFO: Fake field, exist only in values array */
    cok EF0;

    static {
        wok wokVar = wok.DOUBLE;
        cok cokVar = new cok("DOUBLE", 0, 0, 1, wokVar);
        wok wokVar2 = wok.FLOAT;
        cok cokVar2 = new cok("FLOAT", 1, 1, 1, wokVar2);
        wok wokVar3 = wok.LONG;
        cok cokVar3 = new cok("INT64", 2, 2, 1, wokVar3);
        cok cokVar4 = new cok("UINT64", 3, 3, 1, wokVar3);
        wok wokVar4 = wok.INT;
        cok cokVar5 = new cok("INT32", 4, 4, 1, wokVar4);
        cok cokVar6 = new cok("FIXED64", 5, 5, 1, wokVar3);
        cok cokVar7 = new cok("FIXED32", 6, 6, 1, wokVar4);
        wok wokVar5 = wok.BOOLEAN;
        cok cokVar8 = new cok("BOOL", 7, 7, 1, wokVar5);
        wok wokVar6 = wok.STRING;
        cok cokVar9 = new cok("STRING", 8, 8, 1, wokVar6);
        wok wokVar7 = wok.MESSAGE;
        cok cokVar10 = new cok("MESSAGE", 9, 9, 1, wokVar7);
        wok wokVar8 = wok.BYTE_STRING;
        cok cokVar11 = new cok("BYTES", 10, 10, 1, wokVar8);
        cok cokVar12 = new cok("UINT32", 11, 11, 1, wokVar4);
        wok wokVar9 = wok.ENUM;
        cok cokVar13 = new cok("ENUM", 12, 12, 1, wokVar9);
        cok cokVar14 = new cok("SFIXED32", 13, 13, 1, wokVar4);
        cok cokVar15 = new cok("SFIXED64", 14, 14, 1, wokVar3);
        cok cokVar16 = new cok("SINT32", 15, 15, 1, wokVar4);
        cok cokVar17 = new cok("SINT64", 16, 16, 1, wokVar3);
        cok cokVar18 = new cok("GROUP", 17, 17, 1, wokVar7);
        cok cokVar19 = new cok("DOUBLE_LIST", 18, 18, 2, wokVar);
        cok cokVar20 = new cok("FLOAT_LIST", 19, 19, 2, wokVar2);
        cok cokVar21 = new cok("INT64_LIST", 20, 20, 2, wokVar3);
        cok cokVar22 = new cok("UINT64_LIST", 21, 21, 2, wokVar3);
        cok cokVar23 = new cok("INT32_LIST", 22, 22, 2, wokVar4);
        cok cokVar24 = new cok("FIXED64_LIST", 23, 23, 2, wokVar3);
        cok cokVar25 = new cok("FIXED32_LIST", 24, 24, 2, wokVar4);
        cok cokVar26 = new cok("BOOL_LIST", 25, 25, 2, wokVar5);
        cok cokVar27 = new cok("STRING_LIST", 26, 26, 2, wokVar6);
        cok cokVar28 = new cok("MESSAGE_LIST", 27, 27, 2, wokVar7);
        cok cokVar29 = new cok("BYTES_LIST", 28, 28, 2, wokVar8);
        cok cokVar30 = new cok("UINT32_LIST", 29, 29, 2, wokVar4);
        cok cokVar31 = new cok("ENUM_LIST", 30, 30, 2, wokVar9);
        cok cokVar32 = new cok("SFIXED32_LIST", 31, 31, 2, wokVar4);
        cok cokVar33 = new cok("SFIXED64_LIST", 32, 32, 2, wokVar3);
        cok cokVar34 = new cok("SINT32_LIST", 33, 33, 2, wokVar4);
        cok cokVar35 = new cok("SINT64_LIST", 34, 34, 2, wokVar3);
        cok cokVar36 = new cok("DOUBLE_LIST_PACKED", 35, 35, 3, wokVar);
        t = cokVar36;
        cok cokVar37 = new cok("FLOAT_LIST_PACKED", 36, 36, 3, wokVar2);
        cok cokVar38 = new cok("INT64_LIST_PACKED", 37, 37, 3, wokVar3);
        cok cokVar39 = new cok("UINT64_LIST_PACKED", 38, 38, 3, wokVar3);
        cok cokVar40 = new cok("INT32_LIST_PACKED", 39, 39, 3, wokVar4);
        cok cokVar41 = new cok("FIXED64_LIST_PACKED", 40, 40, 3, wokVar3);
        cok cokVar42 = new cok("FIXED32_LIST_PACKED", 41, 41, 3, wokVar4);
        cok cokVar43 = new cok("BOOL_LIST_PACKED", 42, 42, 3, wokVar5);
        cok cokVar44 = new cok("UINT32_LIST_PACKED", 43, 43, 3, wokVar4);
        cok cokVar45 = new cok("ENUM_LIST_PACKED", 44, 44, 3, wokVar9);
        cok cokVar46 = new cok("SFIXED32_LIST_PACKED", 45, 45, 3, wokVar4);
        cok cokVar47 = new cok("SFIXED64_LIST_PACKED", 46, 46, 3, wokVar3);
        cok cokVar48 = new cok("SINT32_LIST_PACKED", 47, 47, 3, wokVar4);
        cok cokVar49 = new cok("SINT64_LIST_PACKED", 48, 48, 3, wokVar3);
        u = cokVar49;
        w = new cok[]{cokVar, cokVar2, cokVar3, cokVar4, cokVar5, cokVar6, cokVar7, cokVar8, cokVar9, cokVar10, cokVar11, cokVar12, cokVar13, cokVar14, cokVar15, cokVar16, cokVar17, cokVar18, cokVar19, cokVar20, cokVar21, cokVar22, cokVar23, cokVar24, cokVar25, cokVar26, cokVar27, cokVar28, cokVar29, cokVar30, cokVar31, cokVar32, cokVar33, cokVar34, cokVar35, cokVar36, cokVar37, cokVar38, cokVar39, cokVar40, cokVar41, cokVar42, cokVar43, cokVar44, cokVar45, cokVar46, cokVar47, cokVar48, cokVar49, new cok("GROUP_LIST", 49, 49, 2, wokVar7), new cok("MAP", 50, 50, 4, wok.VOID)};
        cok[] cokVarArrValues = values();
        v = new cok[cokVarArrValues.length];
        for (cok cokVar50 : cokVarArrValues) {
            v[cokVar50.q] = cokVar50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cok(String str, int i, int i2, int i3, wok wokVar) {
        super(str, i);
        this.q = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            Class cls = wokVar.q;
        }
        if (i3 == 1) {
            wok wokVar2 = wok.VOID;
            wokVar.ordinal();
        }
    }

    public static cok[] values() {
        return (cok[]) w.clone();
    }
}
