package defpackage;

import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class icd implements Predicate {
    public final /* synthetic */ byte a;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        ncd ncdVar = (ncd) obj;
        switch (this.a) {
            case 0:
                return ncdVar.a();
            default:
                return ncdVar.b();
        }
    }
}
