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
public final class sa5 {
    public static final sa5 t;
    public static final sa5 u;
    public static final sa5[] v;
    public static final /* synthetic */ sa5[] w;
    public final byte q;

    /* JADX INFO: Fake field, exist only in values array */
    sa5 EF0;

    static {
        r97 r97Var = r97.DOUBLE;
        sa5 sa5Var = new sa5("DOUBLE", 0, 0, 1, r97Var);
        r97 r97Var2 = r97.FLOAT;
        sa5 sa5Var2 = new sa5("FLOAT", 1, 1, 1, r97Var2);
        r97 r97Var3 = r97.LONG;
        sa5 sa5Var3 = new sa5("INT64", 2, 2, 1, r97Var3);
        sa5 sa5Var4 = new sa5("UINT64", 3, 3, 1, r97Var3);
        r97 r97Var4 = r97.INT;
        sa5 sa5Var5 = new sa5("INT32", 4, 4, 1, r97Var4);
        sa5 sa5Var6 = new sa5("FIXED64", 5, 5, 1, r97Var3);
        sa5 sa5Var7 = new sa5("FIXED32", 6, 6, 1, r97Var4);
        r97 r97Var5 = r97.BOOLEAN;
        sa5 sa5Var8 = new sa5("BOOL", 7, 7, 1, r97Var5);
        r97 r97Var6 = r97.STRING;
        sa5 sa5Var9 = new sa5("STRING", 8, 8, 1, r97Var6);
        r97 r97Var7 = r97.MESSAGE;
        sa5 sa5Var10 = new sa5("MESSAGE", 9, 9, 1, r97Var7);
        r97 r97Var8 = r97.BYTE_STRING;
        sa5 sa5Var11 = new sa5("BYTES", 10, 10, 1, r97Var8);
        sa5 sa5Var12 = new sa5("UINT32", 11, 11, 1, r97Var4);
        r97 r97Var9 = r97.ENUM;
        sa5 sa5Var13 = new sa5("ENUM", 12, 12, 1, r97Var9);
        sa5 sa5Var14 = new sa5("SFIXED32", 13, 13, 1, r97Var4);
        sa5 sa5Var15 = new sa5("SFIXED64", 14, 14, 1, r97Var3);
        sa5 sa5Var16 = new sa5("SINT32", 15, 15, 1, r97Var4);
        sa5 sa5Var17 = new sa5("SINT64", 16, 16, 1, r97Var3);
        sa5 sa5Var18 = new sa5("GROUP", 17, 17, 1, r97Var7);
        sa5 sa5Var19 = new sa5("DOUBLE_LIST", 18, 18, 2, r97Var);
        sa5 sa5Var20 = new sa5("FLOAT_LIST", 19, 19, 2, r97Var2);
        sa5 sa5Var21 = new sa5("INT64_LIST", 20, 20, 2, r97Var3);
        sa5 sa5Var22 = new sa5("UINT64_LIST", 21, 21, 2, r97Var3);
        sa5 sa5Var23 = new sa5("INT32_LIST", 22, 22, 2, r97Var4);
        sa5 sa5Var24 = new sa5("FIXED64_LIST", 23, 23, 2, r97Var3);
        sa5 sa5Var25 = new sa5("FIXED32_LIST", 24, 24, 2, r97Var4);
        sa5 sa5Var26 = new sa5("BOOL_LIST", 25, 25, 2, r97Var5);
        sa5 sa5Var27 = new sa5("STRING_LIST", 26, 26, 2, r97Var6);
        sa5 sa5Var28 = new sa5("MESSAGE_LIST", 27, 27, 2, r97Var7);
        sa5 sa5Var29 = new sa5("BYTES_LIST", 28, 28, 2, r97Var8);
        sa5 sa5Var30 = new sa5("UINT32_LIST", 29, 29, 2, r97Var4);
        sa5 sa5Var31 = new sa5("ENUM_LIST", 30, 30, 2, r97Var9);
        sa5 sa5Var32 = new sa5("SFIXED32_LIST", 31, 31, 2, r97Var4);
        sa5 sa5Var33 = new sa5("SFIXED64_LIST", 32, 32, 2, r97Var3);
        sa5 sa5Var34 = new sa5("SINT32_LIST", 33, 33, 2, r97Var4);
        sa5 sa5Var35 = new sa5("SINT64_LIST", 34, 34, 2, r97Var3);
        sa5 sa5Var36 = new sa5("DOUBLE_LIST_PACKED", 35, 35, 3, r97Var);
        t = sa5Var36;
        sa5 sa5Var37 = new sa5("FLOAT_LIST_PACKED", 36, 36, 3, r97Var2);
        sa5 sa5Var38 = new sa5("INT64_LIST_PACKED", 37, 37, 3, r97Var3);
        sa5 sa5Var39 = new sa5("UINT64_LIST_PACKED", 38, 38, 3, r97Var3);
        sa5 sa5Var40 = new sa5("INT32_LIST_PACKED", 39, 39, 3, r97Var4);
        sa5 sa5Var41 = new sa5("FIXED64_LIST_PACKED", 40, 40, 3, r97Var3);
        sa5 sa5Var42 = new sa5("FIXED32_LIST_PACKED", 41, 41, 3, r97Var4);
        sa5 sa5Var43 = new sa5("BOOL_LIST_PACKED", 42, 42, 3, r97Var5);
        sa5 sa5Var44 = new sa5("UINT32_LIST_PACKED", 43, 43, 3, r97Var4);
        sa5 sa5Var45 = new sa5("ENUM_LIST_PACKED", 44, 44, 3, r97Var9);
        sa5 sa5Var46 = new sa5("SFIXED32_LIST_PACKED", 45, 45, 3, r97Var4);
        sa5 sa5Var47 = new sa5("SFIXED64_LIST_PACKED", 46, 46, 3, r97Var3);
        sa5 sa5Var48 = new sa5("SINT32_LIST_PACKED", 47, 47, 3, r97Var4);
        sa5 sa5Var49 = new sa5("SINT64_LIST_PACKED", 48, 48, 3, r97Var3);
        u = sa5Var49;
        w = new sa5[]{sa5Var, sa5Var2, sa5Var3, sa5Var4, sa5Var5, sa5Var6, sa5Var7, sa5Var8, sa5Var9, sa5Var10, sa5Var11, sa5Var12, sa5Var13, sa5Var14, sa5Var15, sa5Var16, sa5Var17, sa5Var18, sa5Var19, sa5Var20, sa5Var21, sa5Var22, sa5Var23, sa5Var24, sa5Var25, sa5Var26, sa5Var27, sa5Var28, sa5Var29, sa5Var30, sa5Var31, sa5Var32, sa5Var33, sa5Var34, sa5Var35, sa5Var36, sa5Var37, sa5Var38, sa5Var39, sa5Var40, sa5Var41, sa5Var42, sa5Var43, sa5Var44, sa5Var45, sa5Var46, sa5Var47, sa5Var48, sa5Var49, new sa5("GROUP_LIST", 49, 49, 2, r97Var7), new sa5("MAP", 50, 50, 4, r97.VOID)};
        sa5[] sa5VarArrValues = values();
        v = new sa5[sa5VarArrValues.length];
        for (sa5 sa5Var50 : sa5VarArrValues) {
            v[sa5Var50.q] = sa5Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public sa5(String str, int i, int i2, int i3, r97 r97Var) {
        super(str, i);
        this.q = i2;
        int iE = lra.E(i3);
        if (iE == 1 || iE == 3) {
            Class cls = r97Var.q;
        }
        if (i3 == 1) {
            r97Var.ordinal();
        }
    }

    public static sa5 valueOf(String str) {
        return (sa5) Enum.valueOf(sa5.class, str);
    }

    public static sa5[] values() {
        return (sa5[]) w.clone();
    }
}
