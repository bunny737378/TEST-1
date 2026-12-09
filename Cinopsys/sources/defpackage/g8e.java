package defpackage;

import com.cinopsys.movieshows.data.worker.SyncWorker;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g8e implements ut5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ g8e(byte b) {
        this.q = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        switch (this.q) {
            case 0:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 1:
                return (p83) obj;
            case 2:
                return (cu) obj;
            case 3:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).getClass();
                return bool;
            case 4:
                lra.z(obj);
                lra.z(obj2);
                return null;
            case 5:
                return obj == null ? obj2 : obj;
            case 6:
                return ((xqe) obj2).d();
            case 7:
                ctg ctgVar = (ctg) obj;
                ctg ctgVar2 = (ctg) obj2;
                ef8 ef8Var = SyncWorker.i;
                ctgVar.getClass();
                ctgVar2.getClass();
                return Boolean.valueOf(ctgVar.a == ctgVar2.a && ctgVar.d == ctgVar2.d && ctgVar.e == ctgVar2.e);
            case 8:
                wb3 wb3Var = (wb3) obj2;
                if (!(wb3Var instanceof z7h)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? wb3Var : Integer.valueOf(iIntValue + 1);
            case 9:
                z7h z7hVar = (z7h) obj;
                wb3 wb3Var2 = (wb3) obj2;
                if (z7hVar != null) {
                    return z7hVar;
                }
                if (wb3Var2 instanceof z7h) {
                    return (z7h) wb3Var2;
                }
                return null;
            case 10:
                e8h e8hVar = (e8h) obj;
                wb3 wb3Var3 = (wb3) obj2;
                if (wb3Var3 instanceof z7h) {
                    z7h z7hVar2 = (z7h) wb3Var3;
                    yb3 yb3Var = e8hVar.a;
                    Object objB = z7hVar2.b();
                    Object[] objArr = e8hVar.b;
                    int i = e8hVar.d;
                    objArr[i] = objB;
                    z7h[] z7hVarArr = e8hVar.c;
                    e8hVar.d = i + 1;
                    z7hVarArr[i] = z7hVar2;
                }
                return e8hVar;
            default:
                akd.A.j(obj);
                return woi.a;
        }
    }
}
