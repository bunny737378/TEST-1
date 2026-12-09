package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class o98 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ s98 x;
    public final /* synthetic */ Uri y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o98(s98 s98Var, Uri uri, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = s98Var;
        this.y = uri;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((o98) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Uri uri = this.y;
        s98 s98Var = this.x;
        switch (b) {
            case 0:
                return new o98(s98Var, uri, ja3Var, (byte) 0);
            case 1:
                return new o98(s98Var, uri, ja3Var, (byte) 1);
            case 2:
                return new o98(s98Var, uri, ja3Var, (byte) 2);
            default:
                return new o98(s98Var, uri, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        byte b = this.w;
        boolean zDeleteDocument = false;
        Uri uri = this.y;
        s98 s98Var = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                try {
                    zDeleteDocument = DocumentsContract.deleteDocument(s98Var.b.getContentResolver(), uri);
                    break;
                } catch (Throwable th) {
                    leg.g0(s98.g.a, "Delete local backup failed", th);
                }
                return Boolean.valueOf(zDeleteDocument);
            case 1:
                d26.N(obj);
                return Boolean.valueOf(DocumentsContract.deleteDocument(s98Var.b.getContentResolver(), uri));
            case 2:
                d26.N(obj);
                ef8 ef8Var = s98.g;
                return ql2.n1(s98Var.e(uri), new n75((byte) 23));
            default:
                d26.N(obj);
                s98Var.c.getClass();
                hb7 hb7Var = c41.a;
                Context context = s98Var.b;
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                Throwable th2 = null;
                if (inputStreamOpenInputStream == null) {
                    ds.r("Could not reopen backup for verify");
                    return null;
                }
                k66 k66Var = new k66(s06.r0(inputStreamOpenInputStream));
                dp1 dp1Var = new dp1();
                while (true) {
                    long j = 0;
                    try {
                        if (k66Var.F(dp1Var, 8192L) == -1) {
                            long j2 = dp1Var.t;
                            if (j2 > 0) {
                                dp1Var.R(j2);
                            }
                            try {
                                k66Var.close();
                                dp1Var.c();
                            } catch (Throwable th3) {
                                th2 = th3;
                            }
                            break;
                        } else {
                            long jG = dp1Var.g();
                            if (jG > 0) {
                                dp1Var.R(jG);
                            }
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        try {
                            k66Var.close();
                            dp1Var.c();
                        } catch (Throwable th5) {
                            gq4.G(th2, th5);
                        }
                        break;
                    }
                    if (th2 != null) {
                        throw th2;
                    }
                    Cursor cursorQuery = context.getContentResolver().query(this.y, new String[]{"_size"}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            j = cursorQuery.moveToFirst() ? cursorQuery.getLong(0) : 0L;
                            cursorQuery.close();
                            break;
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                nal.g(cursorQuery, th6);
                                throw th7;
                            }
                        }
                    }
                    return new Long(j);
                }
        }
    }
}
