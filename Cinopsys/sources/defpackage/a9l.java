package defpackage;

import android.app.Service;
import android.content.Intent;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a9l implements Runnable {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Cloneable w;

    public /* synthetic */ a9l(z8a z8aVar, int i, k2l k2lVar, Intent intent) {
        this.u = z8aVar;
        this.t = i;
        this.v = k2lVar;
        this.w = intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        Object obj = this.w;
        Object obj2 = this.v;
        int i = this.t;
        Object obj3 = this.u;
        switch (b) {
            case 0:
                ((y8l) ((s2l) obj3).w).a(i, (IOException) obj2, (byte[]) obj);
                break;
            default:
                k2l k2lVar = (k2l) obj2;
                Intent intent = (Intent) obj;
                Service service = (Service) ((z8a) obj3).t;
                qal qalVar = (qal) service;
                if (qalVar.a(i)) {
                    k2lVar.F.b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
                    k2l k2lVar2 = f4l.a(service, null, null, null).x;
                    f4l.m(k2lVar2);
                    k2lVar2.F.a("Completed wakeful intent.");
                    qalVar.b(intent);
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a9l(s2l s2lVar, int i, IOException iOException, byte[] bArr, Map map) {
        this.u = s2lVar;
        this.t = i;
        this.v = iOException;
        this.w = bArr;
    }
}
