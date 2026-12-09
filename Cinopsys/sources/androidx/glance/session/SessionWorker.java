package androidx.glance.session;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.ac3;
import defpackage.ay3;
import defpackage.dbe;
import defpackage.ds;
import defpackage.ji8;
import defpackage.ln3;
import defpackage.nw3;
import defpackage.pbh;
import defpackage.wae;
import defpackage.xc4;

/* JADX INFO: loaded from: classes2.dex */
public final class SessionWorker extends CoroutineWorker {
    public final WorkerParameters g;
    public final wae h;
    public final pbh i;
    public final ac3 j;
    public final String k;

    public SessionWorker(Context context, WorkerParameters workerParameters, wae waeVar, pbh pbhVar, ac3 ac3Var) {
        super(context, workerParameters);
        this.g = workerParameters;
        this.h = waeVar;
        this.i = pbhVar;
        this.j = ac3Var;
        ln3 ln3Var = this.b.b;
        waeVar.getClass();
        String strB = ln3Var.b("KEY");
        if (strB != null) {
            this.k = strB;
        } else {
            ds.r("SessionWorker must be started with a key");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e6 A[Catch: all -> 0x011e, TRY_ENTER, TryCatch #0 {all -> 0x011e, blocks: (B:37:0x00af, B:39:0x00c8, B:46:0x00e6, B:48:0x00fe, B:15:0x0049, B:20:0x005c), top: B:66:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fe A[Catch: all -> 0x011e, PHI: r1 r8 r12
      0x00fe: PHI (r1v10 int) = (r1v9 int), (r1v11 int) binds: [B:15:0x0049, B:47:0x00fc] A[DONT_GENERATE, DONT_INLINE]
      0x00fe: PHI (r8v6 rc0) = (r8v5 rc0), (r8v10 rc0) binds: [B:15:0x0049, B:47:0x00fc] A[DONT_GENERATE, DONT_INLINE]
      0x00fe: PHI (r12v15 java.lang.Object) = (r12v2 java.lang.Object), (r12v20 java.lang.Object) binds: [B:15:0x0049, B:47:0x00fc] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x011e, blocks: (B:37:0x00af, B:39:0x00c8, B:46:0x00e6, B:48:0x00fe, B:15:0x0049, B:20:0x005c), top: B:66:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0108  */
    /* JADX WARN: Code duplicated, block: B:53:0x011b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007b, code lost:
    
        if (r12 != r7) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x011c, code lost:
    
        r8 = r12;
     */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.ja3 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.session.SessionWorker.c(ja3):java.lang.Object");
    }

    @Override // androidx.work.CoroutineWorker
    public final ac3 d() {
        return this.j;
    }

    public SessionWorker(Context context, WorkerParameters workerParameters) {
        this(context, workerParameters, dbe.a, null, null, 24, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SessionWorker(Context context, WorkerParameters workerParameters, wae waeVar, pbh pbhVar, ac3 ac3Var, int i, nw3 nw3Var) {
        wae waeVar2 = (i & 4) != 0 ? dbe.a : waeVar;
        pbh pbhVar2 = (i & 8) != 0 ? new pbh() : pbhVar;
        if ((i & 16) != 0) {
            ay3 ay3Var = xc4.a;
            ac3Var = ji8.a;
        }
        this(context, workerParameters, waeVar2, pbhVar2, ac3Var);
    }
}
