package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class al implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gl t;

    public /* synthetic */ al(gl glVar, byte b) {
        this.q = b;
        this.t = glVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Object value;
        Object value2;
        byte b = this.q;
        woi woiVar = woi.a;
        gl glVar = this.t;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                n5g n5gVar = glVar.h;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, zk.a((zk) value, false, 0, false, false, false, false, false, false, false, false, false, null, false, null, zBooleanValue ? zp7.q : zp7.t, false, 49151)));
                break;
            case 1:
                mj4 mj4Var = (mj4) obj;
                n5g n5gVar2 = glVar.h;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, zk.a((zk) value2, false, 0, false, false, false, false, false, false, false, false, false, null, false, mj4Var != null ? new sp7(mj4Var) : up7.a, null, false, 57343)));
                break;
            case 2:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    glVar.e(new dk(uri));
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                if (uri2 != null) {
                    glVar.e(new dk(uri2));
                }
                break;
        }
        return woiVar;
    }
}
