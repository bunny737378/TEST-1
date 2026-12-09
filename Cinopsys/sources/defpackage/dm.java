package defpackage;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import java.util.Arrays;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public final class dm {
    public int a;
    public Object b;

    public dm(byte b) {
        switch (b) {
            case 5:
                this.b = new long[2];
                break;
            default:
                this.a = 0;
                this.b = new StringBuilder();
                break;
        }
    }

    public final void a(long j) {
        if (c(j)) {
            return;
        }
        int i = this.a;
        long[] jArrCopyOf = (long[]) this.b;
        if (i >= jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(i + 1, jArrCopyOf.length << 1));
            this.b = jArrCopyOf;
        }
        jArrCopyOf[i] = j;
        if (i >= this.a) {
            this.a = i + 1;
        }
    }

    public final void b() {
        this.a = 0;
    }

    public final boolean c(long j) {
        int i = this.a;
        for (int i2 = 0; i2 < i; i2++) {
            if (((long[]) this.b)[i2] == j) {
                return true;
            }
        }
        return false;
    }

    public final em d() {
        zl zlVar = (zl) this.b;
        ContextThemeWrapper contextThemeWrapper = zlVar.a;
        em emVar = new em(contextThemeWrapper, this.a);
        View view = zlVar.e;
        cm cmVar = emVar.y;
        if (view != null) {
            cmVar.n = view;
        } else {
            CharSequence charSequence = zlVar.d;
            if (charSequence != null) {
                cmVar.d = charSequence;
                TextView textView = cmVar.l;
                if (textView != null) {
                    textView.setText(charSequence);
                }
                cmVar.c.setTitle(charSequence);
            }
            Drawable drawable = zlVar.c;
            if (drawable != null) {
                cmVar.j = drawable;
                ImageView imageView = cmVar.k;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    cmVar.k.setImageDrawable(drawable);
                }
            }
        }
        if (zlVar.g != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) zlVar.b.inflate(cmVar.r, (ViewGroup) null);
            int i = zlVar.i ? cmVar.s : cmVar.t;
            ListAdapter bmVar = zlVar.g;
            if (bmVar == null) {
                bmVar = new bm(contextThemeWrapper, i, R.id.text1, null);
            }
            cmVar.o = bmVar;
            cmVar.p = zlVar.j;
            if (zlVar.h != null) {
                alertController$RecycleListView.setOnItemClickListener(new yl(zlVar, cmVar));
            }
            if (zlVar.i) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            cmVar.e = alertController$RecycleListView;
        }
        emVar.setCancelable(true);
        emVar.setCanceledOnTouchOutside(true);
        emVar.setOnCancelListener(null);
        emVar.setOnDismissListener(null);
        wj9 wj9Var = zlVar.f;
        if (wj9Var != null) {
            emVar.setOnKeyListener(wj9Var);
        }
        return emVar;
    }

    public final long e(int i) {
        return ((long[]) this.b)[i];
    }

    public final Date f() {
        return (Date) this.b;
    }

    public final int g() {
        return this.a;
    }

    public final int h() {
        return this.a;
    }

    public final kcb i() {
        return (kcb) this.b;
    }

    public final int j() {
        return this.a;
    }

    public final boolean k() {
        return this.a == 0;
    }

    public final void l(long j) {
        int i = this.a;
        int i2 = 0;
        while (i2 < i) {
            if (j == ((long[]) this.b)[i2]) {
                int i3 = this.a - 1;
                while (i2 < i3) {
                    long[] jArr = (long[]) this.b;
                    int i4 = i2 + 1;
                    jArr[i2] = jArr[i4];
                    i2 = i4;
                }
                this.a--;
                return;
            }
            i2++;
        }
    }

    public final void m(int i) {
        int i2 = this.a;
        if (i < i2) {
            int i3 = i2 - 1;
            while (i < i3) {
                long[] jArr = (long[]) this.b;
                int i4 = i + 1;
                jArr[i] = jArr[i4];
                i = i4;
            }
            this.a--;
        }
    }

    public final void n(xba xbaVar) {
        xba xbaVar2 = xbaVar.b;
        while (xbaVar2 != null) {
            xba xbaVar3 = xbaVar2.e;
            xbaVar2.a(this);
            xbaVar2 = xbaVar3;
        }
    }

    public dm(Context context) {
        int i = em.i(context, 0);
        this.b = new zl(new ContextThemeWrapper(context, em.i(context, i)));
        this.a = i;
    }

    public dm(int i, Date date) {
        this.a = i;
        this.b = date;
    }
}
