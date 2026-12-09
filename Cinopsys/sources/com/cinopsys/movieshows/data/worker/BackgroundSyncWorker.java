package com.cinopsys.movieshows.data.worker;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.d26;
import defpackage.ds;
import defpackage.ef8;
import defpackage.ew0;
import defpackage.i31;
import defpackage.jc3;
import defpackage.l78;
import defpackage.la3;
import defpackage.leg;
import defpackage.n78;
import defpackage.p41;
import defpackage.wv0;
import defpackage.xe8;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class BackgroundSyncWorker extends CoroutineWorker {
    public static final xe8 i = new xe8(26);
    public static final ef8 j = new ef8("BackgroundSyncWorker");
    public final ew0 g;
    public final p41 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundSyncWorker(Context context, WorkerParameters workerParameters, ew0 ew0Var, p41 p41Var) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        ew0Var.getClass();
        p41Var.getClass();
        this.g = ew0Var;
        this.h = p41Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1 A[LOOP:0: B:41:0x00bb->B:43:0x00c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x0129  */
    /* JADX WARN: Code duplicated, block: B:67:0x0130  */
    /* JADX WARN: Code duplicated, block: B:69:0x0134  */
    /* JADX WARN: Code duplicated, block: B:70:0x013b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a7, code lost:
    
        if (r11 != r7) goto L37;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00a7 -> B:37:0x00a9). Please report as a decompilation issue!!! */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.ja3 r11) {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cinopsys.movieshows.data.worker.BackgroundSyncWorker.c(ja3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(wv0 wv0Var, la3 la3Var) {
        i31 i31Var;
        wv0 wv0Var2;
        xe8 xe8Var;
        if (la3Var instanceof i31) {
            i31Var = (i31) la3Var;
            int i2 = i31Var.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                i31Var.A = i2 - Integer.MIN_VALUE;
            } else {
                i31Var = new i31(this, la3Var);
            }
        } else {
            i31Var = new i31(this, la3Var);
        }
        Object obj = i31Var.y;
        int i3 = i31Var.A;
        if (i3 == 0) {
            d26.N(obj);
            ew0 ew0Var = this.g;
            wv0 wv0Var3 = (wv0) ew0Var.m.q.getValue();
            xe8 xe8Var2 = i;
            i31Var.v = xe8Var2;
            i31Var.w = wv0Var;
            i31Var.x = wv0Var3;
            i31Var.A = 1;
            Object objA = ew0Var.a(wv0Var, i31Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
            obj = objA;
            wv0Var2 = wv0Var3;
            xe8Var = xe8Var2;
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wv0Var2 = i31Var.x;
            wv0Var = i31Var.w;
            xe8Var = i31Var.v;
            d26.N(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        xe8Var.getClass();
        wv0Var.getClass();
        wv0Var2.getClass();
        return Boolean.valueOf(wv0Var != wv0Var2 && zBooleanValue);
    }

    public final n78 h(wv0 wv0Var, String str) {
        int i2 = this.b.d;
        ef8 ef8Var = j;
        if (i2 < 3) {
            Objects.toString(wv0Var);
            ef8Var.getClass();
            return new l78();
        }
        leg.X0(ef8Var.a, null, wv0Var + " background sync gave up after " + i2 + " attempts (" + str + ")", false);
        return n78.a();
    }
}
