package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class y9k extends x9k {
    public y9k(hak hakVar, WindowInsets windowInsets) {
        super(hakVar, windowInsets);
    }

    @Override // defpackage.eak
    public hak a() {
        return hak.c(this.c.consumeDisplayCutout(), null);
    }

    @Override // defpackage.w9k, defpackage.eak
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y9k)) {
            return false;
        }
        y9k y9kVar = (y9k) obj;
        return Objects.equals(this.c, y9kVar.c) && Objects.equals(this.g, y9kVar.g) && w9k.M(this.h, y9kVar.h);
    }

    @Override // defpackage.eak
    public bd4 h() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new bd4(displayCutout);
    }

    @Override // defpackage.eak
    public int hashCode() {
        return this.c.hashCode();
    }

    public y9k(hak hakVar, y9k y9kVar) {
        super(hakVar, y9kVar);
    }
}
