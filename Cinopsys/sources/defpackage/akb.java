package defpackage;

import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;

/* JADX INFO: loaded from: classes2.dex */
public final class akb extends ojg implements ut5 {
    public byte A;
    public /* synthetic */ Object B;
    public final /* synthetic */ CharSequence C;
    public final /* synthetic */ long D;
    public final /* synthetic */ bkb E;
    public izg w;
    public v4a x;
    public bkb y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akb(long j, ja3 ja3Var, bkb bkbVar, CharSequence charSequence) {
        super(2, ja3Var);
        this.C = charSequence;
        this.D = j;
        this.E = bkbVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((akb) v((ja3) obj2, vm4.h(obj))).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        akb akbVar = new akb(this.D, ja3Var, this.E, this.C);
        akbVar.B = obj;
        return akbVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        long j;
        v4a v4aVar;
        izg izgVar;
        bkb bkbVar;
        TextClassifier textClassifierH = vm4.h(this.B);
        byte b = this.A;
        if (b == 0) {
            d26.N(obj);
            long j2 = this.D;
            int iG = h5h.g(j2);
            int iF = h5h.f(j2);
            CharSequence charSequence = this.C;
            TextSelection.Request.Builder builder = new TextSelection.Request.Builder(charSequence, iG, iF);
            bkb bkbVar2 = this.E;
            TextSelection.Request.Builder defaultLocales = builder.setDefaultLocales(bkbVar2.d());
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                defaultLocales.setIncludeTextClassification(true);
            }
            TextSelection textSelectionSuggestSelection = textClassifierH.suggestSelection(defaultLocales.build());
            long jC = ual.c(textSelectionSuggestSelection.getSelectionStartIndex(), textSelectionSuggestSelection.getSelectionEndIndex());
            jc3 jc3Var = jc3.q;
            if (i < 31 || textSelectionSuggestSelection.getTextClassification() == null) {
                this.B = null;
                this.z = jC;
                this.A = (byte) 2;
                if (bkbVar2.b(this.C, jC, textClassifierH, this) != jc3Var) {
                    j = jC;
                }
            } else {
                TextClassification textClassification = textSelectionSuggestSelection.getTextClassification();
                textClassification.getClass();
                izg izgVarC = bkbVar2.c(charSequence, jC, textClassification);
                v4aVar = bkbVar2.e;
                this.B = null;
                this.w = izgVarC;
                this.x = v4aVar;
                this.y = bkbVar2;
                this.z = jC;
                this.A = (byte) 1;
                if (v4aVar.c(this) != jc3Var) {
                    izgVar = izgVarC;
                    bkbVar = bkbVar2;
                    j = jC;
                    bkbVar.g.setValue(izgVar);
                }
            }
            return jc3Var;
        }
        if (b == 1) {
            j = this.z;
            bkbVar = this.y;
            v4aVar = this.x;
            izgVar = this.w;
            d26.N(obj);
            try {
                bkbVar.g.setValue(izgVar);
            } finally {
                v4aVar.g(null);
            }
        } else {
            if (b != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.z;
            d26.N(obj);
        }
        return new h5h(j);
    }
}
