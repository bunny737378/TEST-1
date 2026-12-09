package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class un1 implements gt5 {
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ un1(int i, int i2, String str, String str2, String str3, String str4) {
        this.t = i;
        this.u = i2;
        this.w = str;
        this.x = str2;
        this.v = str3;
        this.y = str4;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        int i = 0;
        woi woiVar = woi.a;
        Object obj2 = this.y;
        Object obj3 = this.v;
        Object obj4 = this.x;
        Object obj5 = this.w;
        switch (b) {
            case 0:
                tn1.d((kib) obj, (lib) obj5, (sa9) obj4, ((ab9) obj3).getLayoutDirection(), this.t, this.u, ((wn1) obj2).a);
                break;
            case 1:
                lib[] libVarArr = (lib[]) obj5;
                bo2 bo2Var = (bo2) obj4;
                ab9 ab9Var = (ab9) obj3;
                int[] iArr = (int[]) obj2;
                kib kibVar = (kib) obj;
                int length = libVarArr.length;
                int i2 = 0;
                while (i < length) {
                    lib libVar = libVarArr[i];
                    int i3 = i2 + 1;
                    libVar.getClass();
                    Object objO = libVar.O();
                    shd shdVar = objO instanceof shd ? (shd) objO : null;
                    eh7 layoutDirection = ab9Var.getLayoutDirection();
                    sy1 sy1Var = shdVar != null ? shdVar.c : null;
                    int i4 = this.t;
                    kibVar.g(libVar, sy1Var != null ? sy1Var.t(i4, libVar.q, layoutDirection, libVar, this.u) : bo2Var.b.a(libVar.q, i4, layoutDirection), iArr[i2], 0.0f);
                    i++;
                    i2 = i3;
                }
                break;
            default:
                kad kadVar = (kad) obj;
                kadVar.e(cg5.h(kadVar, this.t, "page", false, this.u), "limit", false);
                kadVar.e((String) obj5, "type", false);
                kadVar.e((String) obj4, "start_at", false);
                kadVar.e((String) obj3, "end_at", false);
                kadVar.e((String) obj2, "extended", false);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ un1(lib libVar, sa9 sa9Var, ab9 ab9Var, int i, int i2, wn1 wn1Var) {
        this.w = libVar;
        this.x = sa9Var;
        this.v = ab9Var;
        this.t = i;
        this.u = i2;
        this.y = wn1Var;
    }

    public /* synthetic */ un1(lib[] libVarArr, bo2 bo2Var, int i, int i2, ab9 ab9Var, int[] iArr) {
        this.w = libVarArr;
        this.x = bo2Var;
        this.t = i;
        this.u = i2;
        this.v = ab9Var;
        this.y = iArr;
    }
}
