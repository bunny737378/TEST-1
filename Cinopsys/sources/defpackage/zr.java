package defpackage;

import android.view.autofill.AutofillId;

/* JADX INFO: loaded from: classes.dex */
public final class zr implements qr0 {
    public final gt a;
    public final vr0 b;
    public final AutofillId c;

    public zr(gt gtVar, vr0 vr0Var) {
        this.a = gtVar;
        this.b = vr0Var;
        gtVar.setImportantForAutofill(1);
        tr0 tr0VarW = bv3.w(gtVar);
        AutofillId autofillId = tr0VarW != null ? (AutofillId) tr0VarW.a : null;
        if (autofillId == null) {
            throw lra.g("Required value was null.");
        }
        this.c = autofillId;
    }
}
