package com.cinopsys.movieshows.data.worker;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.d26;
import defpackage.ds;
import defpackage.em5;
import defpackage.ja3;
import defpackage.jc3;
import defpackage.jm5;
import defpackage.l78;
import defpackage.la3;
import defpackage.n78;

/* JADX INFO: loaded from: classes.dex */
public final class FollowedPeopleBirthdayWorker extends CoroutineWorker {
    public final jm5 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowedPeopleBirthdayWorker(Context context, WorkerParameters workerParameters, jm5 jm5Var) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        jm5Var.getClass();
        this.g = jm5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object c(ja3 ja3Var) {
        em5 em5Var;
        if (ja3Var instanceof em5) {
            em5Var = (em5) ja3Var;
            int i = em5Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                em5Var.x = i - Integer.MIN_VALUE;
            } else {
                em5Var = new em5(this, (la3) ja3Var);
            }
        } else {
            em5Var = new em5(this, (la3) ja3Var);
        }
        Object objB = em5Var.v;
        int i2 = em5Var.x;
        if (i2 == 0) {
            d26.N(objB);
            em5Var.x = 1;
            objB = this.g.b(480000L, em5Var);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        return ((Boolean) objB).booleanValue() ? n78.a() : new l78();
    }
}
