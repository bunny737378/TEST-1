package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class j73 implements i73, l73 {
    public final /* synthetic */ byte a = 0;
    public ClipData b;
    public byte c;
    public boolean d;
    public Uri e;
    public Bundle f;

    public j73(j73 j73Var) {
        ClipData clipData = j73Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = j73Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            ds.i("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            ds.i("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = j73Var.d;
        this.e = j73Var.e;
        this.f = j73Var.f;
    }

    @Override // defpackage.l73
    public final ContentInfo a() {
        return null;
    }

    @Override // defpackage.i73
    public final void b(Uri uri) {
        this.e = uri;
    }

    @Override // defpackage.i73
    public final m73 build() {
        return new m73(new j73(this));
    }

    @Override // defpackage.l73
    public final int c() {
        return this.c;
    }

    @Override // defpackage.l73
    public final ClipData d() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.i73
    public final void e(int i) {
        this.d = i;
    }

    @Override // defpackage.l73
    public final int f() {
        return this.d ? 1 : 0;
    }

    @Override // defpackage.i73
    public final void setExtras(Bundle bundle) {
        this.f = bundle;
    }

    public final String toString() {
        String strValueOf;
        String str;
        switch (this.a) {
            case 1:
                Uri uri = this.e;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.b.getDescription());
                sb.append(", source=");
                byte b = this.c;
                if (b == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (b == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (b == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (b == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (b != 4) {
                    strValueOf = b != 5 ? String.valueOf((int) b) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                boolean z = this.d;
                sb.append(z ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(z ? 1 : 0));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return tb2.q(sb, this.f != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ j73() {
    }
}
