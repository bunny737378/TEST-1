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
public final class ta5 {
    public static final ta5 t;
    public static final ta5 u;
    public static final ta5[] v;
    public static final /* synthetic */ ta5[] w;
    public final byte q;

    /* JADX INFO: Fake field, exist only in values array */
    ta5 EF0;

    static {
        s97 s97Var = s97.DOUBLE;
        ta5 ta5Var = new ta5("DOUBLE", 0, 0, 1, s97Var);
        s97 s97Var2 = s97.FLOAT;
        ta5 ta5Var2 = new ta5("FLOAT", 1, 1, 1, s97Var2);
        s97 s97Var3 = s97.LONG;
        ta5 ta5Var3 = new ta5("INT64", 2, 2, 1, s97Var3);
        ta5 ta5Var4 = new ta5("UINT64", 3, 3, 1, s97Var3);
        s97 s97Var4 = s97.INT;
        ta5 ta5Var5 = new ta5("INT32", 4, 4, 1, s97Var4);
        ta5 ta5Var6 = new ta5("FIXED64", 5, 5, 1, s97Var3);
        ta5 ta5Var7 = new ta5("FIXED32", 6, 6, 1, s97Var4);
        s97 s97Var5 = s97.BOOLEAN;
        ta5 ta5Var8 = new ta5("BOOL", 7, 7, 1, s97Var5);
        s97 s97Var6 = s97.STRING;
        ta5 ta5Var9 = new ta5("STRING", 8, 8, 1, s97Var6);
        s97 s97Var7 = s97.MESSAGE;
        ta5 ta5Var10 = new ta5("MESSAGE", 9, 9, 1, s97Var7);
        s97 s97Var8 = s97.BYTE_STRING;
        ta5 ta5Var11 = new ta5("BYTES", 10, 10, 1, s97Var8);
        ta5 ta5Var12 = new ta5("UINT32", 11, 11, 1, s97Var4);
        s97 s97Var9 = s97.ENUM;
        ta5 ta5Var13 = new ta5("ENUM", 12, 12, 1, s97Var9);
        ta5 ta5Var14 = new ta5("SFIXED32", 13, 13, 1, s97Var4);
        ta5 ta5Var15 = new ta5("SFIXED64", 14, 14, 1, s97Var3);
        ta5 ta5Var16 = new ta5("SINT32", 15, 15, 1, s97Var4);
        ta5 ta5Var17 = new ta5("SINT64", 16, 16, 1, s97Var3);
        ta5 ta5Var18 = new ta5("GROUP", 17, 17, 1, s97Var7);
        ta5 ta5Var19 = new ta5("DOUBLE_LIST", 18, 18, 2, s97Var);
        ta5 ta5Var20 = new ta5("FLOAT_LIST", 19, 19, 2, s97Var2);
        ta5 ta5Var21 = new ta5("INT64_LIST", 20, 20, 2, s97Var3);
        ta5 ta5Var22 = new ta5("UINT64_LIST", 21, 21, 2, s97Var3);
        ta5 ta5Var23 = new ta5("INT32_LIST", 22, 22, 2, s97Var4);
        ta5 ta5Var24 = new ta5("FIXED64_LIST", 23, 23, 2, s97Var3);
        ta5 ta5Var25 = new ta5("FIXED32_LIST", 24, 24, 2, s97Var4);
        ta5 ta5Var26 = new ta5("BOOL_LIST", 25, 25, 2, s97Var5);
        ta5 ta5Var27 = new ta5("STRING_LIST", 26, 26, 2, s97Var6);
        ta5 ta5Var28 = new ta5("MESSAGE_LIST", 27, 27, 2, s97Var7);
        ta5 ta5Var29 = new ta5("BYTES_LIST", 28, 28, 2, s97Var8);
        ta5 ta5Var30 = new ta5("UINT32_LIST", 29, 29, 2, s97Var4);
        ta5 ta5Var31 = new ta5("ENUM_LIST", 30, 30, 2, s97Var9);
        ta5 ta5Var32 = new ta5("SFIXED32_LIST", 31, 31, 2, s97Var4);
        ta5 ta5Var33 = new ta5("SFIXED64_LIST", 32, 32, 2, s97Var3);
        ta5 ta5Var34 = new ta5("SINT32_LIST", 33, 33, 2, s97Var4);
        ta5 ta5Var35 = new ta5("SINT64_LIST", 34, 34, 2, s97Var3);
        ta5 ta5Var36 = new ta5("DOUBLE_LIST_PACKED", 35, 35, 3, s97Var);
        t = ta5Var36;
        ta5 ta5Var37 = new ta5("FLOAT_LIST_PACKED", 36, 36, 3, s97Var2);
        ta5 ta5Var38 = new ta5("INT64_LIST_PACKED", 37, 37, 3, s97Var3);
        ta5 ta5Var39 = new ta5("UINT64_LIST_PACKED", 38, 38, 3, s97Var3);
        ta5 ta5Var40 = new ta5("INT32_LIST_PACKED", 39, 39, 3, s97Var4);
        ta5 ta5Var41 = new ta5("FIXED64_LIST_PACKED", 40, 40, 3, s97Var3);
        ta5 ta5Var42 = new ta5("FIXED32_LIST_PACKED", 41, 41, 3, s97Var4);
        ta5 ta5Var43 = new ta5("BOOL_LIST_PACKED", 42, 42, 3, s97Var5);
        ta5 ta5Var44 = new ta5("UINT32_LIST_PACKED", 43, 43, 3, s97Var4);
        ta5 ta5Var45 = new ta5("ENUM_LIST_PACKED", 44, 44, 3, s97Var9);
        ta5 ta5Var46 = new ta5("SFIXED32_LIST_PACKED", 45, 45, 3, s97Var4);
        ta5 ta5Var47 = new ta5("SFIXED64_LIST_PACKED", 46, 46, 3, s97Var3);
        ta5 ta5Var48 = new ta5("SINT32_LIST_PACKED", 47, 47, 3, s97Var4);
        ta5 ta5Var49 = new ta5("SINT64_LIST_PACKED", 48, 48, 3, s97Var3);
        u = ta5Var49;
        w = new ta5[]{ta5Var, ta5Var2, ta5Var3, ta5Var4, ta5Var5, ta5Var6, ta5Var7, ta5Var8, ta5Var9, ta5Var10, ta5Var11, ta5Var12, ta5Var13, ta5Var14, ta5Var15, ta5Var16, ta5Var17, ta5Var18, ta5Var19, ta5Var20, ta5Var21, ta5Var22, ta5Var23, ta5Var24, ta5Var25, ta5Var26, ta5Var27, ta5Var28, ta5Var29, ta5Var30, ta5Var31, ta5Var32, ta5Var33, ta5Var34, ta5Var35, ta5Var36, ta5Var37, ta5Var38, ta5Var39, ta5Var40, ta5Var41, ta5Var42, ta5Var43, ta5Var44, ta5Var45, ta5Var46, ta5Var47, ta5Var48, ta5Var49, new ta5("GROUP_LIST", 49, 49, 2, s97Var7), new ta5("MAP", 50, 50, 4, s97.VOID)};
        ta5[] ta5VarArrValues = values();
        v = new ta5[ta5VarArrValues.length];
        for (ta5 ta5Var50 : ta5VarArrValues) {
            v[ta5Var50.q] = ta5Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ta5(String str, int i, int i2, int i3, s97 s97Var) {
        super(str, i);
        this.q = i2;
        int iE = lra.E(i3);
        if (iE == 1 || iE == 3) {
            Class cls = s97Var.q;
        }
        if (i3 == 1) {
            s97Var.ordinal();
        }
    }

    public static ta5 valueOf(String str) {
        return (ta5) Enum.valueOf(ta5.class, str);
    }

    public static ta5[] values() {
        return (ta5[]) w.clone();
    }
}
