package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b70 implements r63 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;

    public /* synthetic */ b70(TextView textView, byte b) {
        this.a = b;
        this.b = textView;
    }

    @Override // defpackage.r63
    public final void accept(Object obj) {
        byte b = this.a;
        TextView textView = this.b;
        switch (b) {
            case 0:
                super/*android.widget.TextView*/.setTypeface((Typeface) obj);
                break;
            case 1:
                super/*android.widget.TextView*/.setTypeface((Typeface) obj);
                break;
            default:
                super/*android.widget.TextView*/.setTypeface((Typeface) obj);
                break;
        }
    }
}
