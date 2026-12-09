package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 't' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class ol2 {
    public static final ol2 t;
    public static final ol2 u;
    public static final ol2 v;
    public static final ol2 w;
    public static final ol2 x;
    public static final /* synthetic */ ol2[] y;
    public static final /* synthetic */ ws4 z;
    public final i1g q;

    static {
        i1g i1gVar = i1g.t;
        ol2 ol2Var = new ol2("DATE_ADDED", 0, i1gVar);
        t = ol2Var;
        ol2 ol2Var2 = new ol2("TITLE", 1, i1g.q);
        u = ol2Var2;
        ol2 ol2Var3 = new ol2("YEAR", 2, i1gVar);
        ol2 ol2Var4 = new ol2("RATING", 3, i1gVar);
        ol2 ol2Var5 = new ol2("PLAYS", 4, i1gVar);
        ol2 ol2Var6 = new ol2("UPDATED", 5, i1gVar);
        v = ol2Var6;
        ol2 ol2Var7 = new ol2("ITEM_COUNT", 6, i1gVar);
        w = ol2Var7;
        ol2 ol2Var8 = new ol2("WATCH_PROGRESS", 7, i1gVar);
        x = ol2Var8;
        ol2[] ol2VarArr = {ol2Var, ol2Var2, ol2Var3, ol2Var4, ol2Var5, ol2Var6, ol2Var7, ol2Var8};
        y = ol2VarArr;
        z = new ws4(ol2VarArr);
    }

    public ol2(String str, int i, i1g i1gVar) {
        super(str, i);
        this.q = i1gVar;
    }

    public static ol2 valueOf(String str) {
        return (ol2) Enum.valueOf(ol2.class, str);
    }

    public static ol2[] values() {
        return (ol2[]) y.clone();
    }
}
