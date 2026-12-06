package ayc.npxpndk.oyjnxuesz.shell;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import com.veltrix.documents.R;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.bool.abc_action_bar_embed_tabs);
        TextView textView = (TextView) findViewById(R.attr.SharedValue);
        StringBuilder sb = new StringBuilder();
        sb.append("dpt-shell seem not working.\nApplication: ");
        sb.append(getApplication().getClass().getName());
        textView.setText(sb);
    }
}
