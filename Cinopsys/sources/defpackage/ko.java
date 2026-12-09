package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ko implements co1, hq, yy3 {
    public final /* synthetic */ lo q;

    public /* synthetic */ ko(lo loVar) {
        this.q = loVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yy3
    public final void a(hgc hgcVar) {
        lo loVar = this.q;
        xe8 xe8Var = xe8.R;
        xe8Var.w("AnalyticsConnector now available.");
        io ioVar = (io) hgcVar.get();
        vgl vglVar = new vgl((Object) ioVar, (byte) 7);
        pe8 pe8Var = new pe8();
        jo joVar = (jo) ioVar;
        akd akdVarB = joVar.b("clx", pe8Var);
        if (akdVarB == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register AnalyticsConnectorListener with Crashlytics origin.", null);
            }
            akdVarB = joVar.b("crash", pe8Var);
            if (akdVarB != null) {
                Log.w("FirebaseCrashlytics", "A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.", null);
            }
        }
        if (akdVarB == null) {
            xe8Var.F(null, "Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        xe8Var.w("Registered Firebase Analytics listener.");
        int i = 0;
        p26 p26Var = new p26((byte) 4, (boolean) (0 == true ? 1 : 0));
        ai2 ai2Var = new ai2(vglVar);
        synchronized (loVar) {
            ArrayList arrayList = (ArrayList) loVar.b;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p26Var.b((pe3) obj);
            }
            pe8Var.t = p26Var;
            pe8Var.q = ai2Var;
            loVar.c = p26Var;
            loVar.a = ai2Var;
        }
    }

    @Override // defpackage.co1
    public final void b(pe3 pe3Var) {
        lo loVar = this.q;
        synchronized (loVar) {
            if (((co1) loVar.c) instanceof d84) {
                ((ArrayList) loVar.b).add(pe3Var);
            }
            ((co1) loVar.c).b(pe3Var);
        }
    }

    @Override // defpackage.hq
    public final void k(Bundle bundle) {
        ((hq) this.q.a).k(bundle);
    }
}
