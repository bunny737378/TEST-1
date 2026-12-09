package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ String u;

    public /* synthetic */ fc(qe8 qe8Var, String str, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = str;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        String str = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62) + ' ' + str;
            case 1:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{str}, 1, "Couldn't fetch information for the following receipts: \n %s", sb);
            case 2:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62) + ' ' + str;
            case 3:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{str}, 1, "Acknowledging purchase with token %s", sb2);
            case 4:
                StringBuilder sb3 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb3.append(' ');
                return tb2.r(new Object[]{str}, 1, "Consuming purchase with token %s", sb3);
            case 5:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62) + ' ' + str;
            case 6:
                StringBuilder sb4 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb4.append(' ');
                return tb2.r(new Object[]{str}, 1, "Deleting subscriber attributes for %s from cache", sb4);
            default:
                StringBuilder sb5 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb5.append(' ');
                return tb2.r(new Object[]{str}, 1, "Subscriber attributes synced successfully for App User ID: %s", sb5);
        }
    }
}
