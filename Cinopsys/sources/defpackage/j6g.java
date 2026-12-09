package defpackage;

import android.R;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.TextAttribute;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class j6g implements InputConnection {
    public final my a;
    public final h4a b = new h4a(0, new gt5[16]);
    public final InputConnection c;

    public j6g(my myVar, EditorInfo editorInfo) {
        this.a = myVar;
        this.c = dr4.v(new i6g(this, false), editorInfo, new okb(this, (byte) 16));
    }

    public final r0h a() {
        return this.a.c.f();
    }

    public final void b(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        this.a.a.a++;
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.b.i();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        Objects.toString(completionInfo != null ? completionInfo.getText() : null);
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        Objects.toString(inputContentInfo);
        Objects.toString(bundle);
        if (Build.VERSION.SDK_INT >= 25) {
            return xm4.a(this.c, inputContentInfo, i, bundle);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i, TextAttribute textAttribute) {
        Objects.toString(charSequence);
        Objects.toString(textAttribute);
        String string = charSequence.toString();
        vmb vmbVarR = vmb.r(textAttribute);
        this.a.d(new vw6((byte) 0, i, string, vmbVarR != null && ((hzg) vmbVarR.t).a()));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        my myVar = this.a;
        myVar.d(new tw6(i, i2, myVar, (byte) 1));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        this.a.d(new sw6(i, i2, (byte) 0));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return this.a.a.d();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        this.a.d(new et6((byte) 6));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        return TextUtils.getCapsMode(a(), h5h.g(a().v), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        Objects.toString(extractedTextRequest);
        if ((i & 1) != 0) {
            int i2 = extractedTextRequest != null ? extractedTextRequest.token : 0;
            my myVar = this.a;
            myVar.g.q = true;
            myVar.h.q = i2;
        }
        return c6e.B0(a());
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        if (h5h.d(a().v)) {
            return null;
        }
        r0h r0hVarA = a();
        return r0hVarA.u.subSequence(h5h.g(r0hVarA.v), h5h.f(r0hVarA.v)).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        r0h r0hVarA = a();
        long j = r0hVarA.v;
        CharSequence charSequence = r0hVarA.u;
        int iF = h5h.f(j);
        int iF2 = h5h.f(r0hVarA.v);
        int length = iF2 + i;
        if (((iF2 ^ length) & (i ^ length)) < 0) {
            length = charSequence.length();
        }
        return charSequence.subSequence(iF, Math.min(length, charSequence.length())).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        r0h r0hVarA = a();
        int iG = h5h.g(r0hVarA.v);
        int i3 = iG - i;
        if (((i ^ iG) & (iG ^ i3)) < 0) {
            i3 = 0;
        }
        return r0hVarA.u.subSequence(Math.max(0, i3), h5h.g(r0hVarA.v)).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        switch (i) {
            case R.id.selectAll:
                int length = a().u.length();
                my myVar = this.a;
                myVar.d(new tw6(myVar, 0, length));
                break;
            case R.id.cut:
                b(277);
                break;
            case R.id.copy:
                b(278);
                break;
            case R.id.paste:
                b(279);
                break;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0013  */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        int i2;
        if (i != 0) {
            switch (i) {
                case 2:
                    i2 = 2;
                    break;
                case 3:
                    i2 = 3;
                    break;
                case 4:
                    i2 = 4;
                    break;
                case 5:
                    i2 = 6;
                    break;
                case 6:
                    i2 = 7;
                    break;
                case 7:
                    i2 = 5;
                    break;
                default:
                    i2 = 1;
                    break;
            }
        } else {
            i2 = 1;
        }
        tpd tpdVar = this.a.e;
        if (tpdVar != null) {
            ((h1h) tpdVar.q).w1(i2);
        }
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        int iO;
        Objects.toString(handwritingGesture);
        Objects.toString(executor);
        Objects.toString(intConsumer);
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            if (i >= 34) {
                my myVar = this.a;
                iO = o4.o(myVar.c, handwritingGesture, myVar.i, myVar.j, myVar.k);
            } else {
                iO = 2;
            }
            if (intConsumer == null) {
                return;
            }
            if (executor != null) {
                executor.execute(new u50(intConsumer, iO, (byte) 1));
            } else {
                intConsumer.accept(iO);
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        Objects.toString(bundle);
        return this.c.performPrivateCommand(str, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        Objects.toString(previewableHandwritingGesture);
        Objects.toString(cancellationSignal);
        int i = Build.VERSION.SDK_INT;
        if (i < 34 || i < 34) {
            return false;
        }
        my myVar = this.a;
        return o4.q(myVar.c, previewableHandwritingGesture, myVar.i, cancellationSignal);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0072  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        p4g p4gVar;
        CursorAnchorInfo cursorAnchorInfoA;
        yh3 yh3Var = this.a.f;
        boolean z4 = false;
        boolean z5 = (i & 1) != 0;
        boolean z6 = (i & 2) != 0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            z2 = (i & 16) != 0;
            z3 = (i & 8) != 0;
            boolean z7 = (i & 4) != 0;
            if (i2 >= 34 && (i & 32) != 0) {
                z4 = true;
            }
            if (z2 || z3 || z7 || z4) {
                z = z4;
                z4 = z7;
            } else {
                if (i2 >= 34) {
                    z = true;
                    z4 = true;
                } else {
                    z = z4;
                    z4 = true;
                }
                z2 = z4;
            }
            yh3Var.f = z2;
            yh3Var.g = z3;
            yh3Var.h = z4;
            yh3Var.i = z;
            if (z5 && (cursorAnchorInfoA = yh3Var.a()) != null) {
                j27 j27Var = yh3Var.c;
                j27Var.H().updateCursorAnchorInfo((View) j27Var.t, cursorAnchorInfoA);
            }
            p4gVar = yh3Var.e;
            if (!z6) {
                if (p4gVar != null) {
                    p4gVar.l(null);
                }
                yh3Var.e = null;
                return true;
            }
            if (p4gVar == null && p4gVar.c()) {
                return true;
            }
            yh3Var.e = i53.A(yh3Var.d, null, lc3.v, new k6(yh3Var, (ja3) null, (byte) 17), 1);
            return true;
        }
        z = false;
        z2 = true;
        z3 = z2;
        yh3Var.f = z2;
        yh3Var.g = z3;
        yh3Var.h = z4;
        yh3Var.i = z;
        if (z5) {
            j27 j27Var2 = yh3Var.c;
            j27Var2.H().updateCursorAnchorInfo((View) j27Var2.t, cursorAnchorInfoA);
        }
        p4gVar = yh3Var.e;
        if (!z6) {
            if (p4gVar == null) {
            }
            yh3Var.e = i53.A(yh3Var.d, null, lc3.v, new k6(yh3Var, (ja3) null, (byte) 17), 1);
            return true;
        }
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        yh3Var.e = null;
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        Objects.toString(keyEvent);
        j27 j27Var = this.a.d;
        j27Var.H().dispatchKeyEventFromInputMethod((View) j27Var.t, keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        my myVar = this.a;
        myVar.d(new tw6(i, i2, myVar, (byte) 2));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x01b4  */
    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        f2g f2gVar;
        gn5 j88Var;
        f2g f2gVar2;
        Objects.toString(charSequence);
        if (charSequence == null) {
            return true;
        }
        String string = charSequence.toString();
        ArrayList arrayList = null;
        Spanned spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
        if (spanned != null) {
            ArrayList arrayList2 = null;
            for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
                if (obj instanceof BackgroundColorSpan) {
                    f2gVar2 = new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, ((long) ((BackgroundColorSpan) obj).getBackgroundColor()) << 32, (j0h) null, (wie) null, 63487);
                } else if (obj instanceof ForegroundColorSpan) {
                    f2gVar2 = new f2g(((long) ((ForegroundColorSpan) obj).getForegroundColor()) << 32, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65534);
                } else {
                    if (obj instanceof StrikethroughSpan) {
                        f2gVar = new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.d, (wie) null, 61439);
                    } else {
                        if (obj instanceof StyleSpan) {
                            int style = ((StyleSpan) obj).getStyle();
                            if (style == 1) {
                                f2gVar2 = new f2g(0L, 0L, po5.A, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65531);
                            } else if (style == 2) {
                                f2gVar2 = new f2g(0L, 0L, (po5) null, new fo5(1), (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65527);
                            } else if (style == 3) {
                                f2gVar2 = new f2g(0L, 0L, po5.A, new fo5(1), (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65523);
                            }
                        } else if (obj instanceof TypefaceSpan) {
                            TypefaceSpan typefaceSpan = (TypefaceSpan) obj;
                            String family = typefaceSpan.getFamily();
                            if (e77.i(family, "cursive")) {
                                j88Var = gn5.w;
                            } else if (e77.i(family, "monospace")) {
                                j88Var = gn5.v;
                            } else if (e77.i(family, "sans-serif")) {
                                j88Var = gn5.t;
                            } else if (e77.i(family, "serif")) {
                                j88Var = gn5.u;
                            } else {
                                String family2 = typefaceSpan.getFamily();
                                if (family2 == null || family2.length() == 0) {
                                    j88Var = null;
                                } else {
                                    Typeface typefaceCreate = Typeface.create(family2, 0);
                                    Typeface typeface = Typeface.DEFAULT;
                                    if (e77.i(typefaceCreate, typeface) || e77.i(typefaceCreate, Typeface.create(typeface, 0))) {
                                        typefaceCreate = null;
                                    }
                                    if (typefaceCreate != null) {
                                        j88Var = new j88(new vjk(typefaceCreate));
                                    } else {
                                        j88Var = null;
                                    }
                                }
                            }
                            f2gVar = new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, j88Var, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65503);
                        } else if (obj instanceof UnderlineSpan) {
                            f2gVar = new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61439);
                        }
                        f2gVar2 = null;
                    }
                    f2gVar2 = f2gVar;
                }
                if (f2gVar2 != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(new a40(spanned.getSpanStart(obj), spanned.getSpanEnd(obj), f2gVar2));
                }
            }
            arrayList = arrayList2;
        }
        this.a.d(new uw6(i, string, (List) arrayList, false));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        my myVar = this.a;
        myVar.d(new tw6(myVar, i, i2));
        myVar.l.j(Boolean.FALSE);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        Objects.toString(charSequence);
        if (charSequence == null) {
            return true;
        }
        this.a.d(new vw6((byte) 0, i, charSequence.toString(), false));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i, TextAttribute textAttribute) {
        Objects.toString(charSequence);
        Objects.toString(textAttribute);
        String string = charSequence.toString();
        vmb vmbVarR = vmb.r(textAttribute);
        boolean z = false;
        if (vmbVarR != null && ((hzg) vmbVarR.t).a()) {
            z = true;
        }
        this.a.d(new uw6(i, string, (List) null, z));
        return true;
    }
}
