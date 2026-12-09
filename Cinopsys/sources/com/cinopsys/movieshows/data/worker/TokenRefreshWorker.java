package com.cinopsys.movieshows.data.worker;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.d26;
import defpackage.ds;
import defpackage.ja3;
import defpackage.jc3;
import defpackage.la3;
import defpackage.lph;
import defpackage.n78;
import defpackage.nph;

/* JADX INFO: loaded from: classes.dex */
public final class TokenRefreshWorker extends CoroutineWorker {
    public final nph g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TokenRefreshWorker(Context context, WorkerParameters workerParameters, nph nphVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        nphVar.getClass();
        this.g = nphVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object c(ja3 ja3Var) {
        lph lphVar;
        if (ja3Var instanceof lph) {
            lphVar = (lph) ja3Var;
            int i = lphVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lphVar.x = i - Integer.MIN_VALUE;
            } else {
                lphVar = new lph(this, (la3) ja3Var);
            }
        } else {
            lphVar = new lph(this, (la3) ja3Var);
        }
        Object obj = lphVar.v;
        int i2 = lphVar.x;
        if (i2 == 0) {
            d26.N(obj);
            lphVar.x = 1;
            Object objA = this.g.a(lphVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return n78.a();
    }
}
