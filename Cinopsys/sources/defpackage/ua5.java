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
public final class ua5 {
    public static final ua5 t;
    public static final ua5 u;
    public static final ua5[] v;
    public static final /* synthetic */ ua5[] w;
    public final byte q;

    /* JADX INFO: Fake field, exist only in values array */
    ua5 EF0;

    static {
        t97 t97Var = t97.DOUBLE;
        ua5 ua5Var = new ua5("DOUBLE", 0, 0, 1, t97Var);
        t97 t97Var2 = t97.FLOAT;
        ua5 ua5Var2 = new ua5("FLOAT", 1, 1, 1, t97Var2);
        t97 t97Var3 = t97.LONG;
        ua5 ua5Var3 = new ua5("INT64", 2, 2, 1, t97Var3);
        ua5 ua5Var4 = new ua5("UINT64", 3, 3, 1, t97Var3);
        t97 t97Var4 = t97.INT;
        ua5 ua5Var5 = new ua5("INT32", 4, 4, 1, t97Var4);
        ua5 ua5Var6 = new ua5("FIXED64", 5, 5, 1, t97Var3);
        ua5 ua5Var7 = new ua5("FIXED32", 6, 6, 1, t97Var4);
        t97 t97Var5 = t97.BOOLEAN;
        ua5 ua5Var8 = new ua5("BOOL", 7, 7, 1, t97Var5);
        t97 t97Var6 = t97.STRING;
        ua5 ua5Var9 = new ua5("STRING", 8, 8, 1, t97Var6);
        t97 t97Var7 = t97.MESSAGE;
        ua5 ua5Var10 = new ua5("MESSAGE", 9, 9, 1, t97Var7);
        t97 t97Var8 = t97.BYTE_STRING;
        ua5 ua5Var11 = new ua5("BYTES", 10, 10, 1, t97Var8);
        ua5 ua5Var12 = new ua5("UINT32", 11, 11, 1, t97Var4);
        t97 t97Var9 = t97.ENUM;
        ua5 ua5Var13 = new ua5("ENUM", 12, 12, 1, t97Var9);
        ua5 ua5Var14 = new ua5("SFIXED32", 13, 13, 1, t97Var4);
        ua5 ua5Var15 = new ua5("SFIXED64", 14, 14, 1, t97Var3);
        ua5 ua5Var16 = new ua5("SINT32", 15, 15, 1, t97Var4);
        ua5 ua5Var17 = new ua5("SINT64", 16, 16, 1, t97Var3);
        ua5 ua5Var18 = new ua5("GROUP", 17, 17, 1, t97Var7);
        ua5 ua5Var19 = new ua5("DOUBLE_LIST", 18, 18, 2, t97Var);
        ua5 ua5Var20 = new ua5("FLOAT_LIST", 19, 19, 2, t97Var2);
        ua5 ua5Var21 = new ua5("INT64_LIST", 20, 20, 2, t97Var3);
        ua5 ua5Var22 = new ua5("UINT64_LIST", 21, 21, 2, t97Var3);
        ua5 ua5Var23 = new ua5("INT32_LIST", 22, 22, 2, t97Var4);
        ua5 ua5Var24 = new ua5("FIXED64_LIST", 23, 23, 2, t97Var3);
        ua5 ua5Var25 = new ua5("FIXED32_LIST", 24, 24, 2, t97Var4);
        ua5 ua5Var26 = new ua5("BOOL_LIST", 25, 25, 2, t97Var5);
        ua5 ua5Var27 = new ua5("STRING_LIST", 26, 26, 2, t97Var6);
        ua5 ua5Var28 = new ua5("MESSAGE_LIST", 27, 27, 2, t97Var7);
        ua5 ua5Var29 = new ua5("BYTES_LIST", 28, 28, 2, t97Var8);
        ua5 ua5Var30 = new ua5("UINT32_LIST", 29, 29, 2, t97Var4);
        ua5 ua5Var31 = new ua5("ENUM_LIST", 30, 30, 2, t97Var9);
        ua5 ua5Var32 = new ua5("SFIXED32_LIST", 31, 31, 2, t97Var4);
        ua5 ua5Var33 = new ua5("SFIXED64_LIST", 32, 32, 2, t97Var3);
        ua5 ua5Var34 = new ua5("SINT32_LIST", 33, 33, 2, t97Var4);
        ua5 ua5Var35 = new ua5("SINT64_LIST", 34, 34, 2, t97Var3);
        ua5 ua5Var36 = new ua5("DOUBLE_LIST_PACKED", 35, 35, 3, t97Var);
        t = ua5Var36;
        ua5 ua5Var37 = new ua5("FLOAT_LIST_PACKED", 36, 36, 3, t97Var2);
        ua5 ua5Var38 = new ua5("INT64_LIST_PACKED", 37, 37, 3, t97Var3);
        ua5 ua5Var39 = new ua5("UINT64_LIST_PACKED", 38, 38, 3, t97Var3);
        ua5 ua5Var40 = new ua5("INT32_LIST_PACKED", 39, 39, 3, t97Var4);
        ua5 ua5Var41 = new ua5("FIXED64_LIST_PACKED", 40, 40, 3, t97Var3);
        ua5 ua5Var42 = new ua5("FIXED32_LIST_PACKED", 41, 41, 3, t97Var4);
        ua5 ua5Var43 = new ua5("BOOL_LIST_PACKED", 42, 42, 3, t97Var5);
        ua5 ua5Var44 = new ua5("UINT32_LIST_PACKED", 43, 43, 3, t97Var4);
        ua5 ua5Var45 = new ua5("ENUM_LIST_PACKED", 44, 44, 3, t97Var9);
        ua5 ua5Var46 = new ua5("SFIXED32_LIST_PACKED", 45, 45, 3, t97Var4);
        ua5 ua5Var47 = new ua5("SFIXED64_LIST_PACKED", 46, 46, 3, t97Var3);
        ua5 ua5Var48 = new ua5("SINT32_LIST_PACKED", 47, 47, 3, t97Var4);
        ua5 ua5Var49 = new ua5("SINT64_LIST_PACKED", 48, 48, 3, t97Var3);
        u = ua5Var49;
        w = new ua5[]{ua5Var, ua5Var2, ua5Var3, ua5Var4, ua5Var5, ua5Var6, ua5Var7, ua5Var8, ua5Var9, ua5Var10, ua5Var11, ua5Var12, ua5Var13, ua5Var14, ua5Var15, ua5Var16, ua5Var17, ua5Var18, ua5Var19, ua5Var20, ua5Var21, ua5Var22, ua5Var23, ua5Var24, ua5Var25, ua5Var26, ua5Var27, ua5Var28, ua5Var29, ua5Var30, ua5Var31, ua5Var32, ua5Var33, ua5Var34, ua5Var35, ua5Var36, ua5Var37, ua5Var38, ua5Var39, ua5Var40, ua5Var41, ua5Var42, ua5Var43, ua5Var44, ua5Var45, ua5Var46, ua5Var47, ua5Var48, ua5Var49, new ua5("GROUP_LIST", 49, 49, 2, t97Var7), new ua5("MAP", 50, 50, 4, t97.VOID)};
        ua5[] ua5VarArrValues = values();
        v = new ua5[ua5VarArrValues.length];
        for (ua5 ua5Var50 : ua5VarArrValues) {
            v[ua5Var50.q] = ua5Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ua5(String str, int i, int i2, int i3, t97 t97Var) {
        super(str, i);
        this.q = i2;
        int iE = lra.E(i3);
        if (iE == 1 || iE == 3) {
            Class cls = t97Var.q;
        }
        if (i3 == 1) {
            t97Var.ordinal();
        }
    }

    public static ua5 valueOf(String str) {
        return (ua5) Enum.valueOf(ua5.class, str);
    }

    public static ua5[] values() {
        return (ua5[]) w.clone();
    }
}
