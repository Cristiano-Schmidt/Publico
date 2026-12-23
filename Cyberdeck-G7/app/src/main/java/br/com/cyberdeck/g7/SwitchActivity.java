package br.com.cyberdeck.g7;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Toast;

public class SwitchActivity extends Activity {
    private static final String PERMISSION = "com.termux.permission.RUN_COMMAND";
    private static final int REQUEST_CODE = 101;
    private static final String BASH = "/data/data/com.termux/files/usr/bin/bash";
    private static final String SWITCH = "/data/data/com.termux/files/home/.cyberdeck-g7-switch.sh";
    private static final String HOME = "/data/data/com.termux/files/home";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        if (checkSelfPermission(PERMISSION) == PackageManager.PERMISSION_GRANTED) {
            runSwitch();
        } else {
            requestPermissions(new String[] {PERMISSION}, REQUEST_CODE);
        }
    }

    @Override public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CODE && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            runSwitch();
        } else {
            Toast.makeText(this, "Permita executar comandos no Termux", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void runSwitch() {
        Intent command = new Intent("com.termux.RUN_COMMAND");
        command.setClassName("com.termux", "com.termux.app.RunCommandService");
        command.putExtra("com.termux.RUN_COMMAND_PATH", BASH);
        command.putExtra("com.termux.RUN_COMMAND_ARGUMENTS", new String[]{SWITCH, BuildConfig.SWITCH_MODE});
        command.putExtra("com.termux.RUN_COMMAND_WORKDIR", HOME);
        command.putExtra("com.termux.RUN_COMMAND_BACKGROUND", true);
        command.putExtra("com.termux.RUN_COMMAND_COMMAND_LABEL", "Cyberdeck " + BuildConfig.SWITCH_MODE);
        try {
            startService(command);
            Toast.makeText(this, "Cyberdeck: iniciando " + BuildConfig.SWITCH_MODE, Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Falha no Termux: " + e.getClass().getSimpleName(), Toast.LENGTH_LONG).show();
        }
        finish();
    }
}
