package com.cinopsys.movieshows.data.worker;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.ef8;
import defpackage.g71;
import defpackage.l98;
import defpackage.n61;
import defpackage.s98;

/* JADX INFO: loaded from: classes.dex */
public final class LocalBackupWorker extends CoroutineWorker {
    public static final ef8 k = new ef8("LocalBackupWorker");
    public final s98 g;
    public final l98 h;
    public final g71 i;
    public final n61 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalBackupWorker(Context context, WorkerParameters workerParameters, s98 s98Var, l98 l98Var, g71 g71Var, n61 n61Var) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        s98Var.getClass();
        l98Var.getClass();
        g71Var.getClass();
        n61Var.getClass();
        this.g = s98Var;
        this.h = l98Var;
        this.i = g71Var;
        this.j = n61Var;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd A[PHI: r1 r15
      0x00cd: PHI (r1v5 boolean) = (r1v4 boolean), (r1v7 boolean) binds: [B:45:0x00cb, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r15v23 java.lang.Object) = (r15v22 java.lang.Object), (r15v2 java.lang.Object) binds: [B:45:0x00cb, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:83:0x0183  */
    /* JADX WARN: Code duplicated, block: B:91:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x010c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00f6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x011d, code lost:
    
        if (r9.d(r15, r0) != r12) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0195, code lost:
    
        if (r14.h.c(false, r0) == r12) goto L85;
     */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.ja3 r15) {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cinopsys.movieshows.data.worker.LocalBackupWorker.c(ja3):java.lang.Object");
    }
}
