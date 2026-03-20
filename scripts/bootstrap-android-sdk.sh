#!/usr/bin/env bash
# 在 macOS 默认路径安装 Android SDK 命令行工具，并安装本项目常用组件。
# 用法：bash scripts/bootstrap-android-sdk.sh

set -euo pipefail

SDK="${ANDROID_HOME:-$HOME/Library/Android/sdk}"
CMD_TOOLS_ZIP_URL="https://dl.google.com/android/repository/commandlinetools-mac-11076708_latest.zip"

mkdir -p "$SDK/cmdline-tools"

if [[ ! -x "$SDK/cmdline-tools/latest/bin/sdkmanager" ]]; then
  echo "正在下载并安装 cmdline-tools -> $SDK/cmdline-tools/latest ..."
  tmp="$(mktemp -d)"
  trap 'rm -rf "$tmp"' EXIT
  curl -fsSL -o "$tmp/ct.zip" "$CMD_TOOLS_ZIP_URL"
  unzip -q "$tmp/ct.zip" -d "$tmp"
  rm -rf "$SDK/cmdline-tools/latest"
  mv "$tmp/cmdline-tools" "$SDK/cmdline-tools/latest"
fi

export ANDROID_HOME="$SDK"
echo "ANDROID_HOME=$ANDROID_HOME"

yes | "$SDK/cmdline-tools/latest/bin/sdkmanager" --sdk_root="$SDK" --licenses >/dev/null 2>&1 || true
yes | "$SDK/cmdline-tools/latest/bin/sdkmanager" --sdk_root="$SDK" \
  "platform-tools" \
  "platforms;android-35" \
  "build-tools;35.0.0"

echo "完成。请在项目根目录的 local.properties 中设置："
echo "sdk.dir=$SDK"
