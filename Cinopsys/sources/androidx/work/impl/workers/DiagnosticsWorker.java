package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import defpackage.bki;
import defpackage.df8;
import defpackage.dvg;
import defpackage.gck;
import defpackage.gdk;
import defpackage.idk;
import defpackage.m78;
import defpackage.n78;
import defpackage.o64;
import defpackage.ovg;
import defpackage.sck;
import defpackage.ugd;
import defpackage.wwi;
import defpackage.xa;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    public final m78 c() {
        gck gckVarE = gck.e(this.a);
        gckVarE.getClass();
        WorkDatabase workDatabase = gckVarE.c;
        workDatabase.getClass();
        gdk gdkVarW = workDatabase.w();
        sck sckVarU = workDatabase.u();
        idk idkVarX = workDatabase.x();
        ovg ovgVarT = workDatabase.t();
        dvg dvgVar = gckVarE.b.d;
        List list = (List) bki.P(gdkVarW.a, true, false, new xa(System.currentTimeMillis() - 86400000, (byte) 28));
        ugd ugdVar = gdkVarW.a;
        List list2 = (List) bki.P(ugdVar, true, false, new wwi((byte) 7));
        List list3 = (List) bki.P(ugdVar, true, false, new wwi((byte) 10));
        if (!list.isEmpty()) {
            df8 df8VarE = df8.e();
            String str = o64.a;
            df8VarE.f(str, "Recently completed work:\n\n");
            df8.e().f(str, o64.a(sckVarU, idkVarX, ovgVarT, list));
        }
        if (!list2.isEmpty()) {
            df8 df8VarE2 = df8.e();
            String str2 = o64.a;
            df8VarE2.f(str2, "Running work:\n\n");
            df8.e().f(str2, o64.a(sckVarU, idkVarX, ovgVarT, list2));
        }
        if (!list3.isEmpty()) {
            df8 df8VarE3 = df8.e();
            String str3 = o64.a;
            df8VarE3.f(str3, "Enqueued work:\n\n");
            df8.e().f(str3, o64.a(sckVarU, idkVarX, ovgVarT, list3));
        }
        return n78.a();
    }
}
