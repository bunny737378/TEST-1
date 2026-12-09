package defpackage;

import android.text.Editable;
import android.text.Html;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: classes2.dex */
public final class am6 implements Html.TagHandler {
    @Override // android.text.Html.TagHandler
    public final void handleTag(boolean z, String str, Editable editable, XMLReader xMLReader) {
        if (xMLReader == null || editable == null || !z || !e77.i(str, "ContentHandlerReplacementTag")) {
            return;
        }
        xMLReader.setContentHandler(new f40(xMLReader.getContentHandler(), editable));
    }
}
