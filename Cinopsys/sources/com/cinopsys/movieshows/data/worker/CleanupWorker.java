package com.cinopsys.movieshows.data.worker;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.d26;
import defpackage.ds;
import defpackage.ef8;
import defpackage.ih2;
import defpackage.ja3;
import defpackage.jc3;
import defpackage.jh2;
import defpackage.l78;
import defpackage.la3;
import defpackage.leg;
import defpackage.lh2;
import defpackage.n78;

/* JADX INFO: loaded from: classes.dex */
public final class CleanupWorker extends CoroutineWorker {
    public static final ef8 h = new ef8("CleanupWorker");
    public final ih2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanupWorker(Context context, WorkerParameters workerParameters, ih2 ih2Var) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        ih2Var.getClass();
        this.g = ih2Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object c(ja3 ja3Var) {
        lh2 lh2Var;
        if (ja3Var instanceof lh2) {
            lh2Var = (lh2) ja3Var;
            int i = lh2Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lh2Var.x = i - Integer.MIN_VALUE;
            } else {
                lh2Var = new lh2(this, (la3) ja3Var);
            }
        } else {
            lh2Var = new lh2(this, (la3) ja3Var);
        }
        Object objA = lh2Var.v;
        int i2 = lh2Var.x;
        ef8 ef8Var = h;
        try {
            if (i2 == 0) {
                d26.N(objA);
                ef8Var.getClass();
                ih2 ih2Var = this.g;
                lh2Var.x = 1;
                objA = ih2Var.a(lh2Var);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objA);
            }
            ((jh2) objA).getClass();
            ef8Var.getClass();
            return n78.a();
        } catch (Exception e) {
            leg.g0(ef8Var.a, "Cleanup failed", e);
            return new l78();
        }
    }
}
