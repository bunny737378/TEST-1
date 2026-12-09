package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r0f implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;

    public /* synthetic */ r0f(int i, byte b) {
        this.q = b;
        this.t = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.t;
        switch (b) {
            case 0:
                nx4 nx4Var = (nx4) obj;
                nx4Var.getClass();
                return bjb.i(i, nx4Var.a, "ep-", "-");
            case 1:
                ((fl7) obj).getClass();
                return new x56(v76.e(i));
            case 2:
                ((fl7) obj).getClass();
                return new x56(v76.e(i));
            case 3:
                ((fl7) obj).getClass();
                return new x56(v76.e(i));
            case 4:
                j8e.y((l8e) obj, i + 1.0f);
                return woiVar;
            case 5:
                j8e.y((l8e) obj, i + 1.0f);
                return woiVar;
            case 6:
                bvc.u((kad) obj, i, "person_id", false);
                return woiVar;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                bvc.u((kad) obj, i, "id", false);
                return woiVar;
            case 12:
                return Integer.valueOf((((Integer) obj).intValue() * i) / 4);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return Integer.valueOf(((-i) * ((Integer) obj).intValue()) / 4);
            case 14:
                kad kadVar = (kad) obj;
                kadVar.e(cg5.h(kadVar, i, "page", false, 100), "limit", false);
                return woiVar;
            case 15:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.e(Integer.valueOf(i), "page", false);
                return woiVar;
            case 16:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.e(Integer.valueOf(i), "page", false);
                return woiVar;
            default:
                kad kadVar4 = (kad) obj;
                kadVar4.e(cg5.h(kadVar4, i, "page", false, 100), "limit", false);
                kadVar4.e("true", "include_replies", false);
                return woiVar;
        }
    }
}
