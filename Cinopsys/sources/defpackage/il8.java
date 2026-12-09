package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class il8 implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ il8(byte b) {
        this.q = b;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = true;
        switch (b) {
            case 0:
                ((String) obj).getClass();
                return new gl8();
            case 1:
                k3b k3bVar = (k3b) obj;
                k3bVar.getClass();
                return cg5.m((String) k3bVar.q, "=", as4.K((String) k3bVar.t));
            case 2:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.e("poster", "append_to_response", false);
                return woiVar;
            case 3:
                n29 n29Var = (n29) obj;
                n29Var.getClass();
                int i = n29Var.a - 1;
                return n29.a(n29Var, i >= 0 ? i : 0, 0L, 6);
            case 4:
                ma7 ma7Var = (ma7) obj;
                ma7Var.getClass();
                ma7Var.c = true;
                return woiVar;
            case 5:
                cze czeVar = (cze) obj;
                czeVar.getClass();
                return czeVar.y();
            case 6:
                cze czeVar2 = (cze) obj;
                czeVar2.getClass();
                return czeVar2.g();
            case 7:
                n0a n0aVar = (n0a) obj;
                n0aVar.getClass();
                return n0aVar.f;
            case 8:
                n0a n0aVar2 = (n0a) obj;
                n0aVar2.getClass();
                return n0aVar2.b;
            case 9:
                dy8 dy8Var = ((o89) obj).e;
                if (dy8Var != null) {
                    return dy8Var.a;
                }
                return null;
            case 10:
                dy8 dy8Var2 = ((kr8) obj).b;
                if (dy8Var2 != null) {
                    return dy8Var2.a;
                }
                return null;
            case 11:
                dy8 dy8Var3 = ((qr8) obj).b;
                if (dy8Var3 != null) {
                    return dy8Var3.a;
                }
                return null;
            case 12:
                dy8 dy8Var4 = ((o89) obj).e;
                if (dy8Var4 != null) {
                    return dy8Var4.a;
                }
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                dy8 dy8Var5 = ((m39) obj).e;
                if (dy8Var5 != null) {
                    return dy8Var5.a;
                }
                return null;
            case 14:
                dy8 dy8Var6 = ((o89) obj).e;
                if (dy8Var6 != null) {
                    return dy8Var6.a;
                }
                return null;
            case 15:
                dy8 dy8Var7 = ((d99) obj).c;
                if (dy8Var7 != null) {
                    return dy8Var7.a;
                }
                return null;
            case 16:
                ((Integer) obj).getClass();
                return woiVar;
            case 17:
                return k2a.Y((l1i) obj);
            case 18:
                return ((oy6) obj).b;
            case 19:
                return ((oy6) obj).a;
            case 20:
                vjh vjhVar = (vjh) obj;
                String str = vjhVar.e;
                if (str != null && !xcg.X0(str) && !xcg.X0(vjhVar.c)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 21:
                return k2a.Y((l1i) obj);
            case 22:
                return k2a.Z((hai) obj);
            case 23:
                return ((oy6) obj).b;
            case 24:
                return ((oy6) obj).a;
            case 25:
                vjh vjhVar2 = (vjh) obj;
                String str2 = vjhVar2.e;
                if (str2 != null && !xcg.X0(str2) && !xcg.X0(vjhVar2.c)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 26:
                return ((oy6) obj).b;
            case 27:
                return ((oy6) obj).a;
            case 28:
                cnh cnhVar = (cnh) obj;
                String str3 = cnhVar.e;
                if (str3 != null && !xcg.X0(str3) && !xcg.X0(cnhVar.b)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                return k2a.Z((hai) obj);
        }
    }
}
