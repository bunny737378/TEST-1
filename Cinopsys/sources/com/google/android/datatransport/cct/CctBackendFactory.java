package com.google.android.datatransport.cct;

import android.content.Context;
import defpackage.eq0;
import defpackage.k32;
import defpackage.lhi;
import defpackage.sg3;

/* JADX INFO: loaded from: classes.dex */
public class CctBackendFactory {
    public lhi create(sg3 sg3Var) {
        Context context = ((eq0) sg3Var).a;
        eq0 eq0Var = (eq0) sg3Var;
        return new k32(context, eq0Var.b, eq0Var.c);
    }
}
